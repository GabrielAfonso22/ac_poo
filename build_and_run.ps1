# Script PowerShell para compilar e executar o projeto
New-Item -ItemType Directory -Path out -Force
javac -d out @(Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
if ($LASTEXITCODE -ne 0) { Write-Error "Compilação falhou. Verifique se o JDK (javac) está instalado e no PATH."; exit $LASTEXITCODE }
java -cp out universidade.eventos.Main

