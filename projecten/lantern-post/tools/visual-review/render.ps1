param(
    [string]$AndroidStudio = "C:\Program Files\Android\Android Studio",
    [int]$Height = 760,
    [int]$Route = 3,
    [int]$Lights = 0
)
$ErrorActionPreference = "Stop"
$project = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
$output = Join-Path $project "build\visual-review"
$hostClasses = Join-Path $output "host-classes"
$runtime = Join-Path $AndroidStudio "jbr\bin"
$layout = Join-Path $AndroidStudio "plugins\design-tools\lib\layoutlib.jar"
$api = Join-Path $AndroidStudio "plugins\android\lib\layoutlib-api.jar"
$native = Join-Path $AndroidStudio "plugins\design-tools\resources\layoutlib\data\win\lib64"
$appClasses = Join-Path $project "app\build\intermediates\javac\debug\compileDebugJavaWithJavac\classes"
$resources = Join-Path $project "app\build\intermediates\compile_and_runtime_r_class_jar\debug\processDebugResources\R.jar"
foreach ($path in @($runtime, $layout, $api, $native, $appClasses, $resources)) {
    if (-not (Test-Path -LiteralPath $path)) {
        throw "Missing $path. Build the debug app first and check the Android Studio location."
    }
}
New-Item -ItemType Directory -Force -Path $hostClasses | Out-Null
& (Join-Path $runtime "javac.exe") -proc:none -d $hostClasses -cp "$layout;$api;$AndroidStudio\plugins\android\lib\*" (Join-Path $PSScriptRoot "RenderGame.java") (Join-Path $PSScriptRoot "android\os\Build.java")
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
$env:PATH = "$native;$env:PATH"
$classpath = "$hostClasses;$appClasses;$resources;$layout;$AndroidStudio\plugins\android\lib\*;$AndroidStudio\lib\*"
foreach ($screen in @("home", "play", "help", "pause", "win", "lose", "journal", "settings")) {
    & (Join-Path $runtime "java.exe") --enable-native-access=ALL-UNNAMED "-Dlantern.androidStudio=$AndroidStudio" -cp $classpath RenderGame $project $screen "$Height" (Join-Path $output "$screen-$Height-lights$Lights.png") "$Route" "$Lights"
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
}
Write-Output "Rendered images are in $output. This renders the production Canvas methods, but does not simulate Android lifecycle or input."
