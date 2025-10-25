Write-Host "Starting dummy-Backend-crm application..." -ForegroundColor Green
Write-Host ""

# プロジェクトディレクトリに移動
Set-Location $PSScriptRoot

# JARファイルの存在確認
if (-not (Test-Path "target\dummy-Backend-crm-1.0.0.jar")) {
    Write-Host "Error: JAR file not found. Please run 'mvn clean package' first." -ForegroundColor Red
    Read-Host "Press Enter to continue"
    exit 1
}

Write-Host "JAR file found. Starting application..." -ForegroundColor Green
Write-Host "Access URL: http://localhost:8081/crm/" -ForegroundColor Cyan
Write-Host ""

# Javaコマンドでアプリケーションを起動
java -jar target\dummy-Backend-crm-1.0.0.jar

Write-Host ""
Write-Host "Application stopped." -ForegroundColor Yellow
Read-Host "Press Enter to continue"
