pipeline {
    agent any

    environment {
        DOCKER_IMAGE_NAME = 'loan-eligibility-system'
        DOCKER_HUB_USER = 'melbinalex'
        APP_VERSION = 'latest'
        KUBECONFIG = '/path/to/kubeconfig' // Update for prod
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Build Docker') {
            steps {
                script {
                    dockerImage = docker.build("${DOCKER_HUB_USER}/${DOCKER_IMAGE_NAME}:${APP_VERSION}")
                }
            }
        }

        stage('Push Docker') {
            steps {
                script {
                    docker.withRegistry('https://registry.hub.docker.com', 'dockerhub-creds') {
                        dockerImage.push()
                    }
                }
            }
        }

        stage('Deploy K8s') {
            steps {
                sh 'kubectl apply -f k8s-deployment.yaml'
            }
        }
    }
}
