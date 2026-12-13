
pipeline {
    agent any

    tools {
        jdk 'JDK-25'
        maven 'Maven-3.10.3'
    }

    stages {

        stage('Checkout GitHub') {
            steps {
                echo 'Getting source code from GitHub'
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                echo 'Building Maven project and running JUnit tests'
                bat 'mvn clean verify'
            }
        }

        stage('Build Docker Image') {
            steps {
                echo 'Building BMI Calculator Docker image'
                bat 'docker build -t nagavenihs112/bmi-demo:jenkins-bmi .'
            }
        }

        stage('Push to Docker Hub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKERHUB_USERNAME',
                    passwordVariable: 'DOCKERHUB_TOKEN'
                )]) {
                    powershell '''
                        $env:DOCKERHUB_TOKEN | docker login --username $env:DOCKERHUB_USERNAME --password-stdin
                        if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
                    '''

                    bat 'docker push nagavenihs112/bmi-demo:jenkins-bmi'
                    bat 'docker logout'
                }
            }
        }
    }

    post {
        success {
            echo 'BMI Calculator pipeline completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Check the Jenkins console output.'
        }
    }
}
