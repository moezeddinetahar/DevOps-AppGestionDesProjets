// =============================================================================
//  Pipeline Jenkins - BACKEND (Spring Boot / Maven / Docker)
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
        BACKEND_DIR    = 'backend'
        IMAGE_NAME     = 'gestion-projets-backend'
        DOCKER_CRED_ID = 'dockerhub-credentials'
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
                    sh "docker build -t ${IMAGE_NAME}:${BUILD_NUMBER} ."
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
                    sh '''
                        set -e
                        echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin
                        docker tag ${IMAGE_NAME}:${BUILD_NUMBER} "$DH_USER/${IMAGE_NAME}:${BUILD_NUMBER}"
                        docker tag ${IMAGE_NAME}:${BUILD_NUMBER} "$DH_USER/${IMAGE_NAME}:latest"
                        docker push "$DH_USER/${IMAGE_NAME}:${BUILD_NUMBER}"
                        docker push "$DH_USER/${IMAGE_NAME}:latest"
                        docker logout
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Build OK - JAR archivé, image buildée et poussée sur Docker Hub.'
        }
        failure {
            echo 'Build en échec - consulter la Console Output.'
        }
    }
}
