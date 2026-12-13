
pipeline {
    agent any

    tools {
        maven 'Maven-3.10.3'
    }

    environment {
        DOCKERHUB_REPO = 'YOUR_DOCKERHUB_USERNAME/bmi_calculator'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                bat 'mvn clean verify'
            }
        }

        stage('Verify JAR') {
            steps {
                bat 'jar tf target\\bmi_calculator-0.0.1-SNAPSHOT.jar | findstr BMICalculator.class'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker build -t %DOCKERHUB_REPO%:%BUILD_NUMBER% .'
                bat 'docker tag %DOCKERHUB_REPO%:%BUILD_NUMBER% %DOCKERHUB_REPO%:latest'
            }
        }

        stage('Push to Docker Hub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKERHUB_USERNAME',
                    passwordVariable: 'DOCKERHUB_TOKEN'
                )]) {
                    bat '''
                        echo %DOCKERHUB_TOKEN% | docker login -u %DOCKERHUB_USERNAME% --password-stdin
                        docker push %DOCKERHUB_REPO%:%BUILD_NUMBER%
                        docker push %DOCKERHUB_REPO%:latest
                        docker logout
                    '''
                }
            }
        }
    }
}
