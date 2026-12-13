pipeline {
    agent any

    tools {
        jdk 'JDK 25'
        maven 'Maven-3.10.3'
    }

    stages {

        // Stage 1: Checkout GitHub
        stage('Checkout GitHub') {
            steps {
                echo 'Getting source code from GitHub'
                checkout scm
            }
        }

        // Stage 2: Build Maven project and run JUnit tests
        stage('Build and Test') {
            steps {
                echo 'Building Maven project and running JUnit tests'
                bat 'mvn clean verify'
            }
        }

        // Stage 3: Build Docker image
        stage('Build Docker Image') {
            steps {
                echo 'Building BMI Calculator Docker image'

                bat 'docker build -t nagavenihs112/bmi-demo:jenkins-bmi .'
            }
        }

        // Stage 4: Login and push to Docker Hub
        stage('Push to Docker Hub') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKERHUB_USERNAME',
                        passwordVariable: 'DOCKERHUB_TOKEN'
                    )
                ]) {
                    script {
                        try {
                            echo 'Logging in to Docker Hub'

                            bat '''
                                @echo off
                                echo %DOCKERHUB_TOKEN%| docker login --username %DOCKERHUB_USERNAME% --password-stdin

                                if errorlevel 1 exit /b 1
                            '''

                            echo 'Docker Hub login successful'

                            echo 'Pushing image to Docker Hub'

                            bat 'docker push nagavenihs112/bmi-demo:jenkins-bmi'

                            echo 'Docker image pushed successfully!'

                        } finally {
                            echo 'Logging out from Docker Hub'
                            bat 'docker logout'
                        }
                    }
                }
            }
        }
    }

    post {
        success {
            echo 'BMI Calculator pipeline completed successfully!'
            echo 'Maven build successful!'
            echo 'All JUnit tests passed!'
            echo 'Docker image pushed to Docker Hub!'
        }

        failure {
            echo 'Pipeline failed. Check the Console Output.'
        }

        always {
            echo 'Pipeline execution completed.'
        }
    }
}
