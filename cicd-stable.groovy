node('linux') {
  stage ('Poll') {
    checkout([
      $class: 'GitSCM', branches: [[name: '*/main']], extensions: [],
      userRemoteConfigs: [[url: 'https://github.com/zopencommunity/faissport.git']]])
  }
  stage('Build') {
    build job: 'Port-Pipeline', parameters: [
      string(name: 'PORT_GITHUB_REPO', value: 'https://github.com/zopencommunity/faissport.git'),
      string(name: 'PORT_DESCRIPTION', value: 'Efficient similarity search and clustering of dense vectors'),
      string(name: 'BUILD_LINE', value: 'STABLE')
    ]
  }
}
