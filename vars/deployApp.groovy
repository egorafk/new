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
           sh '''set -e
                 set +x

                curl -fsSL -u "$NEXUS_USER:$NEXUS_PASSWORD"
                -o /opt/salary/advance.jar.tmp 
                "http://192.168.0.124:8081/repository/maven-releases/app/advance-web/$VERSION/advance-web-$VERSION.jar"

                mv /opt/salary/advance.jar.tmp /opt/salary/advance.jar
                sudo -n systemctl restart advance.service
                sudo -n systemctl is-active --quiet advance.service
             '''
       }
}
