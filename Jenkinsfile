
pipeline {
    agent any

    tools {
        jdk 'JDK 25'
        maven 'Maven-3.10.3'
    }

    stages {

        // Stage 1: Checkout source code from GitHub
        stage('Checkout GitHub') {
            steps {
                echo 'Getting source code from GitHub'
                checkout scm
            }
        }

        // Stage 2: Build Maven project and execute JUnit tests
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

        // Stage 4: Login and push image to Docker Hub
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

                            powershell '''
                                $ErrorActionPreference = 'Stop'

                                $env:DOCKERHUB_TOKEN | docker login `
                                    --username $env:DOCKERHUB_USERNAME `
                                    --password-stdin

                                if ($LASTEXITCODE -ne 0) {
                                    throw "Docker Hub login failed"
                                }
                            '''

                            echo 'Docker Hub login successful'

                            echo 'Pushing BMI Calculator image to Docker Hub'
                            bat 'docker push nagavenihs112/bmi-demo:jenkins-bmi'

                            echo 'Docker image pushed successfully'

                        } finally {
                            echo 'Cleaning up Docker Hub login session'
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
            echo 'JUnit tests passed!'
            echo 'Docker image pushed to Docker Hub!'
        }

        failure {
            echo 'Pipeline failed. Check the Jenkins console output.'
        }

        always {
            echo 'Pipeline execution completed.'
        }
    }
}
