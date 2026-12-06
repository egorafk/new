def  call() {
     sh 'mvn -B -ntp -q -Drevision=$VERSION clean package'
}
