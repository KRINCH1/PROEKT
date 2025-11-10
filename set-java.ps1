# Set Java environment for XUITA project
$env:JAVA_HOME = "D:\Java\jdk-17.0.12+7"
$env:PATH = "D:\Java\jdk-17.0.12+7\bin;" + $env:PATH
Write-Host "Java environment set successfully!"
Write-Host "JAVA_HOME: $env:JAVA_HOME"
java -version
