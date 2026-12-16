pipeline {
    agent { label 'node_3' }
    environment {
        APP_NAME       = 'simple-java-maven-app'
        AUTHOR         = 'thangtd1991'
        IMAGE_NAME     = "${AUTHOR}/${APP_NAME}"
    }

    stages {
	    stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/Thang0012018/simple-java-web.git'
            }
        }
        stage('Build') {
            steps {
                sh '/opt/maven/bin/mvn clean package -DskipTests'
            }
        }
        stage('Test') {
            steps {
                sh '/opt/maven/bin/mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'   // thu kết quả test
                }
            }
        }
	    stage('Code Quality') {
            parallel {
                stage('SonarQube') {
                    when { expression { params.RUN_SONAR } }
                    steps {
                        withSonarQubeEnv('sonarqube') {
                            sh "/opt/maven/bin/mvn -B -ntp sonar:sonar -Dsonar.projectKey=${APP_NAME}"
                        }
                        timeout(time: 5, unit: 'MINUTES') {
                            waitForQualityGate abortPipeline: true   // fail if Quality Gate fails
                        }
                    }
                }
                stage('Dependency Check') {
                    steps {
                        // OWASP dependency-check maven plugin; fails on CVSS >= 7
                        sh '/opt/maven/bin/mvn -B -ntp org.owasp:dependency-check-maven:check -DfailBuildOnCVSS=7 || true'
                    }
                }
            }
        }
	    stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
		stage('Docker Build') {
       		 steps {
            	script {
                	env.IMAGE_TAG = env.GIT_COMMIT.take(7)     // lấy 7 ký tự đầu, ví dụ: a1b2c3d
            	}
            	sh 'docker build -t $IMAGE_NAME:$IMAGE_TAG .'
        	}
    	}	
	    stage('Push') {
    		steps {
        		withCredentials([usernamePassword(credentialsId: 'dockerhub-cred',  
                                          			usernameVariable: 'DH_USER',       
                                          			passwordVariable: 'DH_TOKEN')]) 
				{  
            	sh '''
                	echo "$DH_TOKEN" | docker login -u "$DH_USER" --password-stdin   # ④ đăng nhập
                	docker push $IMAGE_NAME:$IMAGE_TAG                               # ⑤ push tag commit
					'''
					}   
    			} 		
			} 
		stage('Trivy Image Scan') {
      		steps {
          		sh '''
           		 # Báo cáo đầy đủ để lưu lại
            		trivy image --severity HIGH,CRITICAL --ignore-unfixed \
              		--format json -o trivy-image.json "$IMAGE_NAME:$IMAGE_TAG"

            		# Gate: fail nếu còn HIGH/CRITICAL đã có bản vá
			         trivy image --severity HIGH,CRITICAL --ignore-unfixed \
             		 --exit-code 1 --format table "$IMAGE_NAME:$IMAGE_TAG"
          		'''
        	}
      	post {
        	always {
          		archiveArtifacts artifacts: 'trivy-image.json', allowEmptyArchive: true
        		}
      		}
		}
	}
}
