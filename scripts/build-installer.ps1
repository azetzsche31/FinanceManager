$ErrorActionPreference = "Stop"

function Show-BuildProgess {
    param (
        [int]$Percent,
        [string]$Status
    )

    Write-Progress -Activity "FinanceManager Installer Builder" -Status $Status -PercentComplete $Percent
}

# Projektverzeichnis ermitteln
$projectRoot = Split-Path -Parent $PSScriptRoot

Set-Location $projectRoot

# Versionsnummer aus pom.xml auslesen
[xml]$pom = Get-Content ".\pom.xml"
$version = $pom.project.version

if ($version -notmatch '^\d+\.\d+\.\d+$')
{
    throw "Installer Erstellung nicht erlaubt. Ungültige Release-Version: $version"
}

$appName = "FinanceManager"
$mainJar = "finance-manager-$version.jar"
$mainClass = "ch.andre.financemanager.FinanceManagerLauncher"

$upgradeUuid = "F5AE42C0-669A-38CB-9F39-4674C931A20F"

# Verzeichnisse definieren

$inputDir = Join-Path $projectRoot "target\jpackage-input-$version"
$outputDir = Join-Path $projectRoot "releases\$version"

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host " FinanceManager Installer Builder" -ForegroundColor Cyan
Write-Host " Version: $version" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Maven-Build ausführen
Write-Host "[1/4] Maven-Build wird gestartet..." -ForegroundColor Yellow

Show-BuildProgess -Percent 0 -Status "Maven-Build wird ausgeführt..."

mvn package

if ($LASTEXITCODE -ne 0) {
    throw "Maven-Build fehlgeschlagen."
}

Write-Host "Maven-Build erfolgreich." -ForegroundColor Green
Write-Host ""

# Prüfen, ob die JAR-Datei vorhanden ist
$jarPath = Join-Path $projectRoot "target\$mainJar"

if (-not (Test-Path $jarPath)) {
    throw "JAR-Datei wurde nicht gefunden: $jarPath"
}

Write-Host "JAR-Datei gefunden: $mainJar" -ForegroundColor Green
Write-Host ""

# Eingabeverzeichnis vorbereiten
Write-Host "[2/4] Installer-Dateien werden vorbereitet..." -ForegroundColor Yellow

Show-BuildProgess -Percent 50 -Status "Windows-Installer wird erstellt..."

if (Test-Path $inputDir) {
    Remove-Item $inputDir -Recurse -Force
}

New-Item -ItemType Directory -Path $inputDir -Force | Out-Null

# Haupt-JAR kopieren
Copy-Item $jarPath -Destination $inputDir

# Bibliotheken kopieren
$libsDir = Join-Path $projectRoot "target\libs"

if (-not (Test-Path $libsDir))
{
    throw "Bibliotheksverzeichnis wurde nicht gefunden: $libsDir"
}

Copy-Item "$libsDir\*.jar" -Destination $inputDir

Write-Host "Installer-Dateien erfolgreich vorbereitet." -ForegroundColor Green
Write-Host ""

# Windows-Installer erstellen
Write-Host "[3/4] Windows-Installer wird erstellt..." -ForegroundColor Yellow

Show-BuildProgess -Percent 75 -Status "Installer wird überprüft..."

New-Item -ItemType Directory -Path $outputDir -Force | Out-Null

$installerPath = Join-Path $outputDir "$appName-$version.exe"

if (Test-Path $installerPath)
{
    throw "Installer existiert bereits: $installerPath"
}

jpackage `
    --type exe `
    --name $appName `
    --app-version $version `
    --input $inputDir `
    --main-jar $mainJar `
    --main-class $mainClass `
    --dest $outputDir `
    --win-upgrade-uuid $upgradeUuid `
    --win-shortcut `
    --win-menu `
    --java-options "-Dfile.encoding=UTF-8" `
    --verbose

if ($LASTEXITCODE -ne 0)
{
    throw "Installer-Erstellung fehlgeschlagen"
}

Write-Host "Windows-Installer erfolgreich erstellt." -ForegroundColor Green
Write-Host ""


# Installer überprüfen
Write-Host "[4/4] Installer wird überprüft..." -ForegroundColor Yellow

if (-not (Test-Path -LiteralPath $installerPath -PathType Leaf))
{
    throw "Installer wurde nicht gefunden: $installerPath"
}

$installer = Get-Item -LiteralPath $installerPath

if ($installer.Length -eq 0)
{
    throw "Die Installer-Datei ist leer."
}

$installerSize = [Math]::Round($installer.Length / 1MB, 2)

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host " Installer erfolgreich erstellt!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""
Write-Host "Version:       $version"
Write-Host "Dateiname:     $($installer.Name)"
Write-Host "Dateigrösse:   $installerSize MB"
Write-Host "Speicherort:   $installerPath"
Write-Host ""

Show-BuildProgess -Percent 100 -Status "Erfolgreich abgeschlossen"

Write-Progress -Activity "FinanceManager Installer Builder" -Completed
