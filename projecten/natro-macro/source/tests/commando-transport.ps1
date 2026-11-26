$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot
$source = Get-Content -LiteralPath (Join-Path $root 'submacros/Communicator.ahk') -Raw
$start = $source.IndexOf('ValidCommandoMessage(msg, sender) {')
if ($start -lt 0) { throw 'Cannot locate Commando transport validator' }
$end = $source.IndexOf('GetMessages(*) {', $start)
if ($end -lt 0) { throw 'Cannot locate end of Commando transport validator' }
$functions = $source.Substring($start, $end - $start)
$fixture = @'
#Requires AutoHotkey v2.0
nowUnix() => 1000
Assert(value, message) {
    if !value {
        FileAppend "FAIL " message "`n", "*"
        ExitApp 1
    }
}
msg := Map("type", "CommandoAssist", "action", "renew", "requestId", "req-42", "altId", 42, "expires", 1120)
Assert(ValidCommandoMessage(msg, "alt"), "valid renewal must be accepted")
Assert(!ValidCommandoMessage(msg, "main"), "renewal must not be accepted from main")
for action in ["request", "done", "cancel"] {
    msg["action"] := action
    Assert(ValidCommandoMessage(msg, "alt"), "existing alt action " action)
}
msg["action"] := "renew", msg["expires"] := 1000
Assert(!ValidCommandoMessage(msg, "alt"), "expired renewal must be rejected")
msg["expires"] := 1901
Assert(!ValidCommandoMessage(msg, "alt"), "excessive lease must be rejected")
msg["expires"] := 1120, msg["altId"] := 0
Assert(!ValidCommandoMessage(msg, "alt"), "invalid alt id must be rejected")
msg["altId"] := 42, msg["requestId"] := ""
Assert(!ValidCommandoMessage(msg, "alt"), "missing request id must be rejected")
FileAppend "PASS Commando transport renewal validation`n", "*"
ExitApp 0
'@
$testFile = Join-Path ([IO.Path]::GetTempPath()) ("natro-transport-test-" + [guid]::NewGuid().ToString('N') + '.ahk')
try {
    [IO.File]::WriteAllText($testFile, ($fixture + "`r`n" + $functions), [Text.UTF8Encoding]::new($true))
    $process = Start-Process -FilePath (Join-Path $root 'submacros/AutoHotkey32.exe') -ArgumentList @('/ErrorStdOut', ('"' + $testFile + '"')) -Wait -PassThru -NoNewWindow
    if ($process.ExitCode -ne 0) { throw "Commando transport test failed with exit code $($process.ExitCode)" }
} finally {
    Remove-Item -LiteralPath $testFile -ErrorAction SilentlyContinue
}
