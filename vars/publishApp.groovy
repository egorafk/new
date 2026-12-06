def call() {
     withVault(
         configuration: [
             vaultUrl: 'http://192.168.0.124:8200',
             vaultCredentialId: 'vault-approle',
             engineVersion: 2
                        ],
        vaultSecrets: [[
             path: 'secret/jenkins/nexus',
             secretValues: [
                 [envVar: 'NEXUS_USER', vaultKey: 'user'],
                 [envVar: 'NEXUS_PASSWORD', vaultKey: 'password']
                           ]
                      ]]
               )
        {
          withMaven(mavenSettingsConfig: 'nexus-settings') {
                sh 'mvn -B -ntp -Drevision=$VERSION deploy -DskipTests'
              }
        }
}
