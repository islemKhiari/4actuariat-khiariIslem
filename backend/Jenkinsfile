cat << 'EOF' > ~/projet-devops/4actuariat-khiariIslem/Jenkinsfile
pipeline {
    agent any

    stages {
        stage('Build & Test') {
            steps {
                dir('backend/backend') {
                    sh './mvnw clean test'
                }
            }
        }
    }
}
EOF
