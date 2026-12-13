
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

        // Stage 4: Diagnose Docker Hub credentials
        stage('Check Docker Hub Credentials') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKERHUB_USERNAME',
                        passwordVariable: 'DOCKERHUB_TOKEN'
                    )
                ]) {
                    powershell '''
                        Write-Host "===== DOCKER CREDENTIAL CHECK ====="

                        Write-Host "Username: $env:DOCKERHUB_USERNAME"

                        if ([string]::IsNullOrWhiteSpace($env:DOCKERHUB_TOKEN)) {
                            Write-Host "Token status: EMPTY"
                            exit 1
                        }

                        Write-Host "Token status: PRESENT"
                        Write-Host "Token length: $($env:DOCKERHUB_TOKEN.Length)"

                        Write-Host "===== END CHECK ====="
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'BMI Calculator build and test completed successfully!'
            echo 'Docker image created successfully!'
            echo 'Docker credential diagnostic completed.'
            echo 'Check the console output for credential details.'
        }

        failure {
            echo 'Pipeline failed. Check the Jenkins console output.'
        }

        always {
            echo 'Pipeline execution completed.'
        }
    }
}
