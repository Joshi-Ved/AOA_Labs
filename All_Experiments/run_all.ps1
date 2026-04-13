$ErrorActionPreference = 'Stop'

$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$repoRoot = Split-Path -Parent $scriptDir

Set-Location $repoRoot

function Get-PythonCommand {
    if (Get-Command py -ErrorAction SilentlyContinue) {
        return @{ Command = "py"; PrefixArgs = @("-3") }
    }

    if (Get-Command python -ErrorAction SilentlyContinue) {
        return @{ Command = "python"; PrefixArgs = @() }
    }

    throw "Python not found. Install Python 3 to run this script."
}

function Run-PythonScript {
    param(
        [string]$scriptPath,
        [hashtable]$pythonCmd
    )

    Write-Host ""
    Write-Host "=== Python: $scriptPath ===" -ForegroundColor Cyan

    $fullArgs = @()
    $fullArgs += $pythonCmd.PrefixArgs
    $fullArgs += $scriptPath

    & $pythonCmd.Command @fullArgs

    if ($LASTEXITCODE -ne 0) {
        throw "Python script failed: $scriptPath"
    }
}

function Run-JavaProgram {
    param(
        [string]$folder,
        [string]$javaFile,
        [string]$className
    )

    Write-Host ""
    Write-Host "=== Java: $folder/$javaFile ===" -ForegroundColor Yellow

    Push-Location (Join-Path $repoRoot $folder)
    try {
        javac $javaFile
        if ($LASTEXITCODE -ne 0) {
            throw "Compilation failed: $folder/$javaFile"
        }

        java $className
        if ($LASTEXITCODE -ne 0) {
            throw "Execution failed: $folder/$className"
        }
    }
    finally {
        Pop-Location
    }
}

Write-Host "Running all AOA experiments one by one..." -ForegroundColor Green

$pythonCmd = Get-PythonCommand

$pythonScripts = @(
    "Binary_Searh/Binnary1.py",
    "Liner_Search/linear1.py",
    "Recursion_Tree/recursion_tree.py",
    "Masters_Theorem/masters_theorem.py",
    "Fractional_Knapsack/fractional_knapsack.py",
    "Zero_One_Knapsack/zero_one_knapsack.py",
    "Binary_Tree/binary_search_tree.py",
    "B_Tree/b_tree.py",
    "B+tree/bplustree.py",
    "Red_Black_Tree/red_black_tree.py",
    "Floyd_Warshall/floyd_warshall.py"
)

$javaPrograms = @(
    @{ folder = "B+tree"; javaFile = "Btreep.java"; className = "Btreep" },
    @{ folder = "Recursion_Tree"; javaFile = "RecursionTree.java"; className = "RecursionTree" },
    @{ folder = "Masters_Theorem"; javaFile = "MastersTheorem.java"; className = "MastersTheorem" },
    @{ folder = "Fractional_Knapsack"; javaFile = "FractionalKnapsack.java"; className = "FractionalKnapsack" },
    @{ folder = "Zero_One_Knapsack"; javaFile = "ZeroOneKnapsack.java"; className = "ZeroOneKnapsack" },
    @{ folder = "Binary_Tree"; javaFile = "BinarySearchTree.java"; className = "BinarySearchTree" },
    @{ folder = "B_Tree"; javaFile = "BTree.java"; className = "BTree" },
    @{ folder = "Red_Black_Tree"; javaFile = "RedBlackTree.java"; className = "RedBlackTree" },
    @{ folder = "Floyd_Warshall"; javaFile = "FloydWarshall.java"; className = "FloydWarshall" },
    @{ folder = "LCS_Dynamic_Programming"; javaFile = "LongestCommonSubsequence.java"; className = "LongestCommonSubsequence" },
    @{ folder = "NP_Hard_NP_Complete"; javaFile = "NPHardAndNPCompleteDemo.java"; className = "NPHardAndNPCompleteDemo" },
    @{ folder = "Genetic_Algorithm"; javaFile = "GeneticAlgorithmOptimization.java"; className = "GeneticAlgorithmOptimization" }
)

foreach ($script in $pythonScripts) {
    Run-PythonScript -scriptPath $script -pythonCmd $pythonCmd
}

foreach ($program in $javaPrograms) {
    Run-JavaProgram -folder $program.folder -javaFile $program.javaFile -className $program.className
}

Write-Host ""
Write-Host "All experiments executed successfully." -ForegroundColor Green
