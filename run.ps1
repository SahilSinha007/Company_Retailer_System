# Run CompanyRetailerSystem with Java 21
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
$env:Path = "C:\Program Files\Java\jdk-21\bin;" + $env:Path

Write-Host "Using Java 21..." -ForegroundColor Green
java -version
Write-Host "`nRunning CompanyRetailerSystem..." -ForegroundColor Green
java -cp "bin;lib\mysql-connector-j-9.5.0.jar" Main
