def zero_one_knapsack(values, weights, capacity):
    n = len(values)
    dp = [[0] * (capacity + 1) for _ in range(n + 1)]

    print("0/1 Knapsack Trace")
    print("------------------")
    print(f"Capacity = {capacity}")

    for i in range(1, n + 1):
        value = values[i - 1]
        weight = weights[i - 1]

        for w in range(capacity + 1):
            if weight <= w:
                include_value = value + dp[i - 1][w - weight]
                exclude_value = dp[i - 1][w]
                dp[i][w] = max(include_value, exclude_value)
            else:
                dp[i][w] = dp[i - 1][w]

        print(f"After item {i - 1} (value={value}, weight={weight}): {dp[i]}")

    selected_indices = []
    w = capacity
    for i in range(n, 0, -1):
        if dp[i][w] != dp[i - 1][w]:
            selected_indices.append(i - 1)
            w -= weights[i - 1]

    selected_indices.reverse()

    print(f"Selected item indices: {selected_indices}")
    print(f"Final Result: Maximum value = {dp[n][capacity]}")
    return dp[n][capacity], selected_indices


if __name__ == "__main__":
    values = [60, 100, 120]
    weights = [10, 20, 30]
    capacity = 50

    zero_one_knapsack(values, weights, capacity)
