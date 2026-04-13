# AOA Experiments - One Command Runner

This folder lets you run all Python and Java experiments one by one using a single command.

## Run from workspace root

Open PowerShell in `c:\Projects\AOA_labs` and run:

```powershell
.\All_Experiments\run_all.ps1
```

If PowerShell blocks script execution, run:

```powershell
powershell -ExecutionPolicy Bypass -File .\All_Experiments\run_all.ps1
```

## What it runs

### Python experiments
1. `Binary_Searh/Binnary1.py`
2. `Liner_Search/linear1.py`
3. `Recursion_Tree/recursion_tree.py`
4. `Masters_Theorem/masters_theorem.py`
5. `Fractional_Knapsack/fractional_knapsack.py`
6. `Zero_One_Knapsack/zero_one_knapsack.py`
7. `Binary_Tree/binary_search_tree.py`
8. `B_Tree/b_tree.py`
9. `B+tree/bplustree.py`
10. `Red_Black_Tree/red_black_tree.py`
11. `Floyd_Warshall/floyd_warshall.py`

### Java experiments
1. `B+tree/Btreep.java`
2. `Recursion_Tree/RecursionTree.java`
3. `Masters_Theorem/MastersTheorem.java`
4. `Fractional_Knapsack/FractionalKnapsack.java`
5. `Zero_One_Knapsack/ZeroOneKnapsack.java`
6. `Binary_Tree/BinarySearchTree.java`
7. `B_Tree/BTree.java`
8. `Red_Black_Tree/RedBlackTree.java`
9. `Floyd_Warshall/FloydWarshall.java`
10. `LCS_Dynamic_Programming/LongestCommonSubsequence.java`
11. `NP_Hard_NP_Complete/NPHardAndNPCompleteDemo.java`
12. `Genetic_Algorithm/GeneticAlgorithmOptimization.java`

The script compiles each Java file and then runs it.
