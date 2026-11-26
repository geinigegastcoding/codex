$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot
$out = Join-Path $root 'build\rules-tests'
New-Item -ItemType Directory -Force -Path $out | Out-Null
$javac = Join-Path $env:JAVA_HOME 'bin\javac.exe'
$java = Join-Path $env:JAVA_HOME 'bin\java.exe'
& $javac -d $out (Join-Path $root 'app\src\main\java\com\veilshard\game\Game.java') (Join-Path $root 'tests\GameRulesTest.java')
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
& $java -cp $out com.veilshard.game.GameRulesTest
exit $LASTEXITCODE
