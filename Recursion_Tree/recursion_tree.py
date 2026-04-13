import math


def print_recursion_tree_cost(n, a, b):
    print("Recursion Tree Analysis")
    print("-----------------------")
    print(f"Recurrence: T(n) = {a}T(n/{b}) + n")

    level = 0
    subproblems = 1
    size = float(n)
    total_internal_cost = 0.0

    while size >= 1:
        level_cost = subproblems * size
        total_internal_cost += level_cost
        print(
            f"Level {level}: nodes={subproblems}, subproblem_size={size:.2f}, "
            f"work_per_level≈{level_cost:.2f}"
        )
        subproblems *= a
        size /= b
        level += 1

    leaf_cost = subproblems * 1.0
    print(f"Leaf level: nodes={subproblems}, leaf_cost≈{leaf_cost:.2f}")
    print(f"Estimated total cost≈{total_internal_cost + leaf_cost:.2f}")
    print("Asymptotic result: Theta(n log n) for this example.")


if __name__ == "__main__":
    print_recursion_tree_cost(n=16, a=2, b=2)
