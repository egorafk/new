def call() {
    withVault(
        configuration: [
           vaultUrl: 'http://192.168.0.124:8200',
           vaultCredentialId: 'vault-approle',
           engineVersion: 2
                       ],
        vaultSecrets: [[
            path: 'secret/jenkins/sonarqube',
            secretValues: [
               [envVar: 'SONAR_TOKEN', vaultKey: 'token']
                          ]
                      ]]
             )
        {
            withSonarQubeEnv('sonar') {
                sh 'mvn -B -ntp -q -Drevision=$VERSION org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=advance -Dsonar.token="$SONAR_TOKEN"' 
                                      }
        }
   }
