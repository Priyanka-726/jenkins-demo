pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                bat 'javac App.java'
            }
        }

        stage('Test') {
            steps {
                bat 'javac Test.java'
                bat 'java Test'
            }
        }

        stage('Run') {
            steps {
                bat 'java App'
            }
        }
    }
}
