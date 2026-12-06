@Library('advance-library') _

pipeline {

    agent any

    parameters {
        string(name: 'BASE_VERSION', defaultValue: '2.0', description: 'base vesrion')
    }

    environment {
          JAVA_HOME = "/usr/lib/jvm/java-17-openjdk-amd64"
          PATH = "${env.JAVA_HOME}/bin:${env.PATH}"
          VERSION = "${params.BASE_VERSION}.${env.BUILD_NUMBER}"
    }

    stages {
        stage('Build') {
            steps { 
                    buildApp()
                       }
                 }

        stage("SonarQube testing") {
            steps { 
                   sonarAnalysis()
                }
            }

        stage("Quality Gate") {
             steps {
                     qualityGate()
                 }
            }

        stage("Push to nexus") {
             steps {
                   publishApp()
                   }
            }

        stage('Deploy app to host') {
            steps {
                deployApp()
              }
           }
     }
}
