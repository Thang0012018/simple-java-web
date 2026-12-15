pipeline {
    agent { label 'node_3' }

    stages {
	stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/Thang0012018/simple-java-web.git'
            }
        }
        stage('Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }
        stage('Test') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'   // thu kết quả test
                }
            }
        }
	stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
    }
}
