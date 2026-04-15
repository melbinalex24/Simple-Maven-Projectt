pipeline {
    agent any

    environment {
        DOCKER_IMAGE_NAME = 'loan-eligibility-system'
        DOCKER_HUB_USER = 'melbinalex24'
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
                sh 'cd loan-eligibility-system && mvn test'
            }
            post {
                always {
                    junit 'loan-eligibility-system/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Build') {
            steps {
                sh 'cd loan-eligibility-system && mvn clean package -DskipTests'
            }
        }

        stage('Build Docker') {
            steps {
                script {
                    dockerImage = docker.build("${DOCKER_HUB_USER}/${DOCKER_IMAGE_NAME}:${APP_VERSION}", "loan-eligibility-system")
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
                sh 'cd loan-eligibility-system && kubectl apply -f k8s-deployment.yaml'
            }
        }
    }
}
