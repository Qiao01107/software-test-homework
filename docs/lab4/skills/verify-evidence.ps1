$ErrorActionPreference = 'Stop'
Set-Location -LiteralPath $PSScriptRoot
$baseline = Get-Content -LiteralPath 'evidence/final-baseline-hashes.json' -Raw | ConvertFrom-Json
foreach ($item in $baseline) {
    if ((Get-FileHash -LiteralPath $item.Path -Algorithm SHA256).Hash -ne $item.Hash) {
        throw "Baseline changed: $($item.Path)"
    }
}
$existingAfter = @(Get-ChildItem -LiteralPath '../../../src/main' -Recurse -File |
    Get-FileHash -Algorithm SHA256 | Select-Object Path,Hash)
$existingAfter | ConvertTo-Json | Set-Content -Encoding utf8 'evidence/existing-business-after.json'
$existingBefore = Get-Content -LiteralPath 'evidence/existing-business-before.json' -Raw | ConvertFrom-Json
foreach ($item in $existingBefore) {
    if ((Get-FileHash -LiteralPath $item.Path -Algorithm SHA256).Hash -ne $item.Hash) {
        throw "Existing business source changed: $($item.Path)"
    }
}
foreach ($className in @('skillslab4CalculatorTest', 'skillslab4StudentTest')) {
    if ((Get-FileHash -LiteralPath "$className.java").Hash -ne
        (Get-FileHash -LiteralPath "../../../src/test/java/com/example/lab4/$className.java").Hash) {
        throw "Delivery copy differs: $className"
    }
}
$run = Get-ChildItem -LiteralPath 'evidence/runs' -Directory | Sort-Object Name | Select-Object -Last 1
$suites = @()
$cases = @()
foreach ($file in Get-ChildItem -LiteralPath (Join-Path $run.FullName 'surefire-reports') -Filter 'TEST-*.xml') {
    [xml]$document = Get-Content -LiteralPath $file.FullName -Raw
    $suite = $document.testsuite
    $caseNodes = @($suite.SelectNodes('testcase'))
    if ($caseNodes.Count -ne [int]$suite.tests) { throw 'XML test count mismatch' }
    $suites += [pscustomobject]@{
        name = $suite.name; tests = [int]$suite.tests
        passed = [int]$suite.tests - [int]$suite.failures - [int]$suite.errors - [int]$suite.skipped
        failures = [int]$suite.failures; errors = [int]$suite.errors; skipped = [int]$suite.skipped
        seconds = $suite.time
    }
    foreach ($case in $caseNodes) {
        $result = 'Passed'
        if ($case.SelectSingleNode('failure')) { $result = 'Failure' }
        if ($case.SelectSingleNode('error')) { $result = 'Error' }
        if ($case.SelectSingleNode('skipped')) { $result = 'Skipped' }
        $cases += [pscustomobject]@{ class = $suite.name; name = $case.name; result = $result }
    }
}
$summary = [ordered]@{
    verified_at = (Get-Date -Format o)
    run_id = $run.Name
    source_and_test_baseline_unchanged = $true
    existing_business_source_unchanged = $true
    delivery_copies_identical = $true
    tests = ($suites | Measure-Object tests -Sum).Sum
    passed = ($suites | Measure-Object passed -Sum).Sum
    failures = ($suites | Measure-Object failures -Sum).Sum
    errors = ($suites | Measure-Object errors -Sum).Sum
    skipped = ($suites | Measure-Object skipped -Sum).Sum
    suites = $suites
    cases = $cases
}
if ($summary.tests -ne 8 -or $summary.passed -ne 6 -or $summary.failures -ne 1 -or
    $summary.errors -ne 1 -or $summary.skipped -ne 0) { throw 'Result differs from task expectation' }
$summary | ConvertTo-Json -Depth 6 | Set-Content -Encoding utf8 'evidence/result-summary.json'
$summary | ConvertTo-Json -Depth 6
