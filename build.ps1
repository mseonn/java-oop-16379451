$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
New-Item -ItemType Directory -Force build/classes | Out-Null
$sources = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object FullName
& javac --release 17 -encoding UTF-8 -d build/classes $sources
if ($LASTEXITCODE -ne 0) { throw 'Compilation failed' }
& jar --create --file story.jar --main-class story.Main -C build/classes .
if ($LASTEXITCODE -ne 0) { throw 'JAR creation failed' }
Write-Host 'Created story.jar'
