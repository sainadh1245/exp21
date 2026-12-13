pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo 'Cloning GitHub Repository'

                git branch: 'main',
                    url: 'https://github.com/sainadh1245/exp21.git'

                echo 'Compiling Java Application'
                sh 'javac Main.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing Java Application'
                sh 'java Main'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Application Deployed Successfully'
            }
        }
    }
}
