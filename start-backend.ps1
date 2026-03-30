$backendDir = Join-Path $PSScriptRoot "backend"

if (-not (Test-Path $backendDir)) {
  Write-Error "Backend folder not found at $backendDir"
  exit 1
}

Push-Location $backendDir
try {
  cmd /c mvnw.cmd spring-boot:run
} finally {
  Pop-Location
}
