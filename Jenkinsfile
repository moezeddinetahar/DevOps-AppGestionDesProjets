// =============================================================================
//  Pipeline Jenkins - BACKEND (Spring Boot / Maven / SonarQube / Docker)
// =============================================================================
pipeline {
    agent any

    tools {
        maven 'Maven-3.9'
        jdk   'JDK-21'
    }

    triggers {
        githubPush()
    }

    options {
        skipDefaultCheckout(true)
        disableConcurrentBuilds()
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    environment {
        BACKEND_DIR       = 'backend'
        DOCKER_REPO       = 'moezta/gestion-projets-backend'
        DOCKER_CRED_ID    = 'dockerhub-credentials'
        SONAR_PROJECT_KEY = 'gestion-projets-back'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Tests unitaires') {
            steps {
                dir("${BACKEND_DIR}") {
                    sh 'mvn -B clean test'
                }
            }
            post {
                always {
                    junit testResults: "${BACKEND_DIR}/target/surefire-reports/*.xml",
                          allowEmptyResults: true
                }
            }
        }

        stage('SonarQube') {
            steps {
                dir("${BACKEND_DIR}") {
                    // 'SonarQube' = nom du serveur dans Manage Jenkins > System
                    withSonarQubeEnv('SonarQube') {
                        sh 'mvn -B compile sonar:sonar -Dsonar.projectKey=$SONAR_PROJECT_KEY -Dsonar.host.url=$SONAR_HOST_URL -Dsonar.token=$SONAR_AUTH_TOKEN'
                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                dir("${BACKEND_DIR}") {
                    sh 'mvn -B package -DskipTests'
                }
            }
        }

        stage('Archivage du livrable') {
            steps {
                archiveArtifacts artifacts: "${BACKEND_DIR}/target/*.jar",
                                 excludes: "${BACKEND_DIR}/target/*.original",
                                 fingerprint: true
            }
        }

        stage('Build image Docker') {
            steps {
                dir("${BACKEND_DIR}") {
                    sh "docker build -t ${DOCKER_REPO}:${BUILD_NUMBER} -t ${DOCKER_REPO}:latest ."
                }
            }
        }

        stage('Push Docker Hub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: "${DOCKER_CRED_ID}",
                    usernameVariable: 'DH_USER',
                    passwordVariable: 'DH_PASS'
                )]) {
                    sh """
                        set -e
                        echo "\$DH_PASS" | docker login -u "\$DH_USER" --password-stdin
                        docker push ${DOCKER_REPO}:${BUILD_NUMBER}
                        docker push ${DOCKER_REPO}:latest
                        docker logout
                    """
                }
            }
        }
    }

    post {
        success {
            echo "Build OK - Analyse Sonar validée - Image poussée sur https://hub.docker.com/r/${DOCKER_REPO}"
        }
        failure {
            echo 'Build en échec - consulter la Console Output.'
        }
    }
}
