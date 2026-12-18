pipeline {

    agent any

    options {
        timestamps()
    }

    stages {

        stage('Verify Tools') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
            }
        }

        stage('Compile Framework') {
            steps {
                bat 'mvn -f webtestingframework/pom.xml clean test-compile'
            }
        }

        stage('Execute Selenium Tests') {
            steps {
                bat 'mvn -f webtestingframework/pom.xml test -Dheadless=true'
            }
        }

    }

    post {

        always {
            junit testResults: 'webtestingframework/target/surefire-reports/TEST-*.xml',
                  allowEmptyResults: false
        }

        success {
            echo 'Selenium automation pipeline passed.'
        }

        failure {
            echo 'Pipeline failed. Check the console output and test reports.'
        }
    }
}