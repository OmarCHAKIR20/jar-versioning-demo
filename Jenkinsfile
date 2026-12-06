pipeline {
	agent any
    tools {
        maven 'maven3.9'
        // No jdk line needed: the Jenkins and agent images already include Java 21
    }

	environment {
		// Each build gets its own version: 1.0.1, 1.0.2, ...
		APP_VERSION = "1.0.${env.BUILD_NUMBER}"
	}

	stages {
		stage('Fetch code') {
			steps {
				git branch: 'main', url: 'https://github.com/OmarCHAKIR20/jar-versioning-demo.git'
			}
		}



		stage('Build') {
			steps {
				// Stamp the build version into pom.xml (workspace only), then build the jar
				sh 'mvn -B versions:set -DnewVersion=${APP_VERSION} -DgenerateBackupFiles=false'
				sh 'mvn install -DskipTests'
			}
			post {
				success {
					echo 'Build stage completed successfully.'
					archiveArtifacts artifacts: '**/target/*.jar', fingerprint: true
				}
			}
		}

        stage('Unit Tests') {
			steps {
				sh 'mvn test'
			}
		}

        stage('Checkstyle Analysis') {
			steps {
				sh 'mvn checkstyle:checkstyle'
			}
		}

        stage('Sonar Analysis') {
			environment {
				scannerHome = tool 'sonar8.0'
			}
			steps {
				withSonarQubeEnv('sonarserver') {
					sh '''${scannerHome}/bin/sonar-scanner \
						-Dsonar.projectKey=jar-versioning-demo \
						-Dsonar.projectName=jar-versioning-demo \
						-Dsonar.projectVersion=1.0 \
						-Dsonar.sources=src/main/java \
						-Dsonar.tests=src/test/java \
						-Dsonar.java.binaries=target/classes \
						-Dsonar.junit.reportPaths=target/surefire-reports \
						-Dsonar.java.checkstyle.reportPaths=target/checkstyle-result.xml'''
				}
			}
		}

        stage('SONAR Quality Gate') {
            steps {
                timeout(time: 1, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
		}

        stage('Upload to Nexus') {
			steps {
				nexusArtifactUploader(
					nexusVersion: 'nexus3',
					protocol: 'http',
					nexusUrl: 'nexus:8081',          // service name, not localhost
					repository: 'maven-releases',
					credentialsId: 'nexuslogin',
					groupId: 'com.example',
					version: "${APP_VERSION}",
					artifacts: [
						[artifactId: 'jar-versioning-demo',
						 classifier: '',
						 file: "target/jar-versioning-demo-${APP_VERSION}.jar",
						 type: 'jar']
					]
				)
			}
		}
	}

	post {
		success {
			echo 'Pipeline completed successfully.'
			slackSend channel: '#all-omar',
				color: 'good',
				message: "SUCCESS: ${env.JOB_NAME} #${env.BUILD_NUMBER} finished in ${currentBuild.durationString.replace(' and counting', '')}\n${env.BUILD_URL}"
		}
		failure {
			echo 'Pipeline failed.'
			slackSend channel: '#all-omar',
				color: 'danger',
				message: "FAILURE: ${env.JOB_NAME} #${env.BUILD_NUMBER} failed after ${currentBuild.durationString.replace(' and counting', '')}\n${env.BUILD_URL}"
		}
		
	}
}
