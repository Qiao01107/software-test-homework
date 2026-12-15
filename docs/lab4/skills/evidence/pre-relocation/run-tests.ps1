$ErrorActionPreference = 'Stop'
Set-Location -LiteralPath $PSScriptRoot
$runId = Get-Date -Format 'yyyyMMddTHHmmsszzz'
$runId = $runId.Replace(':', '')
$runDirectory = Join-Path 'evidence/runs' $runId
New-Item -ItemType Directory -Path $runDirectory -Force | Out-Null
$started = Get-Date -Format o
$ErrorActionPreference = 'Continue'
& mvn clean test *> (Join-Path $runDirectory 'maven-test.log')
$mavenExit = $LASTEXITCODE
$ErrorActionPreference = 'Stop'
$finished = Get-Date -Format o
if (Test-Path -LiteralPath 'target/surefire-reports') {
    Copy-Item -LiteralPath 'target/surefire-reports' -Destination $runDirectory -Recurse
}
Copy-Item -LiteralPath (Join-Path $runDirectory 'maven-test.log') -Destination 'maven-test.log'
[ordered]@{
    run_id = $runId
    started = $started
    finished = $finished
    working_directory = $PSScriptRoot
    command = 'mvn clean test'
    exit_code = $mavenExit
    evidence_directory = $runDirectory
} | ConvertTo-Json | Set-Content -Encoding utf8 (Join-Path $runDirectory 'execution.json')
Get-Content -LiteralPath (Join-Path $runDirectory 'execution.json')
Get-Content -LiteralPath (Join-Path $runDirectory 'maven-test.log') -Tail 65
exit $mavenExit
