pipeline {
	// Run on agent1 (label "docker"): it has the Docker CLI for the image build
	agent { label 'docker' }
    tools {
        maven 'maven3.9'
        // No jdk line needed: the Jenkins and agent images already include Java 21
    }

	environment {
		// Each build gets its own version: 1.0.1, 1.0.2, ...
		APP_VERSION = "1.0.${env.BUILD_NUMBER}"
		// Nexus Docker registry (repository "docker-hosted", port 8082).
		// "localhost" works here because Docker itself (on the Mac) does the push.
		REGISTRY = 'localhost:8082'
		IMAGE = "${REGISTRY}/jar-versioning-demo"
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

        stage('Build Docker Image') {
			steps {
				// Uses the Dockerfile in the repo; tags the image with the build version and "latest"
				sh 'docker build -t ${IMAGE}:${APP_VERSION} -t ${IMAGE}:latest .'
				sh 'docker image ls ${IMAGE}'
			}
		}

        stage('Push to Nexus Registry') {
			steps {
				withCredentials([usernamePassword(credentialsId: 'nexuslogin',
						usernameVariable: 'NEXUS_USER', passwordVariable: 'NEXUS_PASS')]) {
					sh '''
						echo "$NEXUS_PASS" | docker login ${REGISTRY} -u "$NEXUS_USER" --password-stdin
						docker push ${IMAGE}:${APP_VERSION}
						docker push ${IMAGE}:latest
					'''
				}
			}
			post {
				always {
					// Log out and delete the versioned copy on this machine; it now lives in Nexus
					sh 'docker logout ${REGISTRY} || true'
					sh 'docker rmi ${IMAGE}:${APP_VERSION} || true'
				}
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
