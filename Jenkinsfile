pipeline {
    agent { label 'agent1' }

    stages {
        stage('Build') {
            steps {
                sh './mvnw -B clean package'
            }
        }
        stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
    }
}
