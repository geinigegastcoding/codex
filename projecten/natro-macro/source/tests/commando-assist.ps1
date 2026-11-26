$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot
$source = Get-Content -LiteralPath (Join-Path $root 'submacros/natro_macro.ahk') -Raw
$start = $source.IndexOf("`nnm_CommandoAssistDue() {")
$endDue = $source.IndexOf("`nnm_CommandoAssistFinish(job, reset := true) {", $start)
$startPending = $source.IndexOf("`nnm_CommandoAssistPending() {", $endDue)
$end = $source.IndexOf("`nnm_sendInstructions(instuctions) {", $startPending)
if ($start -lt 0 -or $endDue -lt 0 -or $startPending -lt 0 -or $end -lt 0) { throw 'Cannot locate Commando assist functions' }
$functions = $source.Substring($start + 1, $endDue - $start - 1) + $source.Substring($startPending, $end - $startPending)
$routeStart = $source.IndexOf("`n`t`tif (MoveSpeedNum < 34)`r`n", $source.IndexOf("nm_Commando(helper := false)"))
$routeEnd = $source.IndexOf("`n`t`tif (helper && (!nm_CommandoAssistPending()", $routeStart)
if ($routeStart -lt 0 -or $routeEnd -lt 0) { throw 'Cannot locate Commando route' }
$route = $source.Substring($routeStart + 1, $routeEnd - $routeStart - 1)
$fixture = @'
#Requires AutoHotkey v2.0
fakeNow := 1000
AccountTypes := {Main: "Main Acc", TadAlt: "Tad Alt", Disabled: "Disabled"}
CommunicationStyles := {Socket: "Socket", Discord: "Discord"}
CommandoAssistEnabled := 1, CommunicationStyle := "Socket", MacroState := 2, AccountType := "Main Acc"
CommandoAssistJob := 0, CommandoAssistBusy := false, CommandoAssistReply := "", CommandoAssistRequest := ""
CommandoCheck := 1, HiveBees := 15, LastCommando := 0, MonsterRespawnTime := 0, CommandoAssistRetryAfter := 0
FwdKey := "F", BackKey := "B", LeftKey := "L", RightKey := "R", SC_Space := "Space"
nowUnix() => fakeNow
nm_setStatus(*) {
}
nm_sendInstructions(*) => 1
Assert(cond, name) {
    if !cond {
        FileAppend "FAIL " name "`n", "*"
        ExitApp 1
    }
}
Req(action, id, alt, expires := 1300) => Map("action", action, "requestId", id, "altId", alt, "expires", expires)
nm_CommandoAssistMessage(Req("request", "r1", 3))
Assert(nm_CommandoAssistPending() && CommandoAssistJob["requestId"] = "r1", "fresh request queued")
nm_CommandoAssistMessage(Req("request", "r2", 4))
Assert(CommandoAssistJob["requestId"] = "r1", "competing request cannot replace active job")
nm_CommandoAssistMessage(Req("renew", "r1", 4, 1400))
Assert(CommandoAssistJob["expires"] = 1300, "wrong alt cannot renew")
nm_CommandoAssistMessage(Req("renew", "r2", 3, 1400))
Assert(CommandoAssistJob["expires"] = 1300, "wrong request cannot renew")
nm_CommandoAssistMessage(Req("renew", "r1", 3, 1400))
fakeNow := 1301
Assert(nm_CommandoAssistPending(), "matching renewal keeps helper active after original expiry")
fakeNow := 1400
Assert(!nm_CommandoAssistPending(), "helper stops when renewal expires")
fakeNow := 1000
nm_CommandoAssistMessage(Req("request", "r1", 3))
nm_CommandoAssistMessage(Req("done", "r1", 4))
Assert(nm_CommandoAssistPending(), "wrong alt cannot finish")
nm_CommandoAssistMessage(Req("done", "r2", 3))
Assert(nm_CommandoAssistPending(), "wrong request cannot finish")
nm_CommandoAssistMessage(Req("done", "r1", 3))
Assert(!nm_CommandoAssistPending(), "matching completion clears active job")
nm_CommandoAssistMessage(Req("request", "r3", 3))
nm_CommandoAssistMessage(Req("cancel", "r3", 3))
Assert(!nm_CommandoAssistPending(), "matching cancel clears active job")
nm_CommandoAssistMessage(Req("request", "stale", 3, 999))
Assert(!nm_CommandoAssistPending(), "stale request rejected")
CommandoAssistEnabled := 0
nm_CommandoAssistMessage(Req("request", "off", 3))
Assert(!nm_CommandoAssistPending(), "disabled ignores request")
CommandoAssistEnabled := 1, CommandoAssistBusy := true
nm_CommandoAssistMessage(Req("request", "busy", 3))
Assert(!nm_CommandoAssistPending(), "busy helper does not queue")
CommandoAssistBusy := false, AccountType := "Tad Alt", CommandoAssistRequest := "r1", CommandoAssistReply := ""
Assert(!nm_CommandoAssistDue(), "boss is not due before cooldown")
fakeNow := 1801
Assert(nm_CommandoAssistDue(), "boss becomes due after cooldown")
CommandoAssistRetryAfter := 2101
Assert(!nm_CommandoAssistDue(), "failed attempt waits before retry")
fakeNow := 2101
Assert(nm_CommandoAssistDue(), "failed attempt becomes due after retry delay")
HiveBees := 14
Assert(!nm_CommandoAssistDue(), "unreachable boss cannot interrupt gathering")
HiveBees := 15, fakeNow := 1000
nm_CommandoAssistMessage(Map("action", "ready", "requestId", "other", "expires", 1300))
Assert(CommandoAssistReply = "", "unmatched reply ignored")
nm_CommandoAssistMessage(Map("action", "ready", "requestId", "r1", "expires", 1300))
Assert(CommandoAssistReply = "ready", "matching reply accepted")
CommandoAssistReply := "", CommunicationStyle := "Discord"
nm_CommandoAssistMessage(Map("action", "ready", "requestId", "r1", "expires", 1300))
Assert(CommandoAssistReply = "", "Discord mode ignored")
for speed in [20, 35] {
    owner := BuildRoute(false, speed), helper := BuildRoute(true, speed)
    Assert(InStr(owner, "[F:1]") && InStr(owner, "[B:9]") && InStr(owner, "[B:0.5]"), "owner keeps entry and return route")
    Assert(!InStr(helper, "[F:1]") && !InStr(helper, "[B:9]") && InStr(helper, "[R:3]"), "helper stops before owner entry and moves right")
}
FileAppend "PASS Commando assist request lifecycle`n", "*"
ExitApp 0
'@
$routeFunctions = @'
nm_Walk(tiles, key, key2 := 0) => "[" key ":" tiles "]"
BuildRoute(helper, speed) {
    global FwdKey, BackKey, LeftKey, RightKey, SC_Space
    MoveSpeedNum := speed, movement := ""
'@ + "`r`n" + $route + "`r`n    return movement`r`n}`r`n"
$testFile = Join-Path ([IO.Path]::GetTempPath()) ("natro-commando-test-" + [guid]::NewGuid().ToString('N') + '.ahk')
try {
    [IO.File]::WriteAllText($testFile, ($fixture + "`r`n" + $functions + "`r`n" + $routeFunctions), [Text.UTF8Encoding]::new($true))
    $process = Start-Process -FilePath (Join-Path $root 'submacros/AutoHotkey32.exe') -ArgumentList @('/ErrorStdOut', ('"' + $testFile + '"')) -Wait -PassThru -NoNewWindow
    if ($process.ExitCode -ne 0) { throw "Commando assist test failed with exit code $($process.ExitCode)" }
} finally {
    Remove-Item -LiteralPath $testFile -ErrorAction SilentlyContinue
}
