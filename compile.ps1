# Compile CompanyRetailerSystem with Java 21
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
$env:Path = "C:\Program Files\Java\jdk-21\bin;" + $env:Path

Write-Host "Using Java 21..." -ForegroundColor Green
java -version

Write-Host "`nCleaning bin directory..." -ForegroundColor Green
if (Test-Path "bin") {
    Remove-Item -Recurse -Force "bin\*"
}

Write-Host "`nCompiling project..." -ForegroundColor Green
javac -d bin -sourcepath src -cp "lib\mysql-connector-j-9.5.0.jar" src\Main.java src\dao\*.java src\db\*.java src\model\*.java src\ui\*.java

if ($LASTEXITCODE -eq 0) {
    Write-Host "`nCompilation successful!" -ForegroundColor Green
} else {
    Write-Host "`nCompilation failed!" -ForegroundColor Red
}
