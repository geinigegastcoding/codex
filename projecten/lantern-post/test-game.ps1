param([switch]$IncludeHumanish)
$ErrorActionPreference = "Stop"
if ([string]::IsNullOrWhiteSpace($env:JAVA_HOME)) {
    throw "Set JAVA_HOME to a JDK (version 17 or later) before running the tests."
}
$javac = Join-Path $env:JAVA_HOME "bin\javac.exe"
$java = Join-Path $env:JAVA_HOME "bin\java.exe"
if (-not (Test-Path -LiteralPath $javac) -or -not (Test-Path -LiteralPath $java)) {
    throw "Set JAVA_HOME to a JDK (version 17 or later) before running the tests."
}
$output = Join-Path $PSScriptRoot "build\logic-tests"
New-Item -ItemType Directory -Force -Path $output | Out-Null
$source = Join-Path $PSScriptRoot "app\src\main\java\com\lanternpost\game\GameState.java"
$tests = Join-Path $PSScriptRoot "app\src\test\java\com\lanternpost\game\GameStateTest.java"
$stress = Join-Path $PSScriptRoot "app\src\test\java\com\lanternpost\game\DeepAuditTest.java"
$simulation = Join-Path $PSScriptRoot "app\src\test\java\com\lanternpost\game\RouteSimulation.java"
$humanish = Join-Path $PSScriptRoot "app\src\test\java\com\lanternpost\game\HumanishSimulation.java"
& $javac --release 8 -d $output $source $tests $stress $simulation $humanish
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
& $java -cp $output com.lanternpost.game.GameStateTest
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
& $java -cp $output com.lanternpost.game.DeepAuditTest
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
& $java -cp $output com.lanternpost.game.RouteSimulation
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
if ($IncludeHumanish) {
    $log = Join-Path $output "humanish-results.txt"
    & $java -cp $output com.lanternpost.game.HumanishSimulation | Out-File -FilePath $log -Encoding UTF8
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
    Get-Content -LiteralPath $log | Select-String -Pattern '^SUMMARY|^ASSUMPTIONS'
    Write-Output "Full imperfect-player simulation output: $log"
}
exit 0
