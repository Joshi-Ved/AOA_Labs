def fractional_knapsack(values, weights, capacity):
    items = []
    for i in range(len(values)):
        ratio = values[i] / weights[i]
        items.append((ratio, values[i], weights[i], i))

    items.sort(reverse=True)

    total_value = 0.0
    print("Fractional Knapsack Trace")
    print("-------------------------")
    print(f"Capacity = {capacity}")

    for ratio, value, weight, original_index in items:
        if capacity <= 0:
            break

        if weight <= capacity:
            capacity -= weight
            total_value += value
            print(
                f"Take full item {original_index}: value={value}, weight={weight}, "
                f"ratio={ratio:.2f}, remaining_capacity={capacity}"
            )
        else:
            fraction = capacity / weight
            added_value = value * fraction
            total_value += added_value
            print(
                f"Take {fraction:.2f} of item {original_index}: value_added={added_value:.2f}, "
                f"remaining_capacity=0"
            )
            capacity = 0

    print(f"Final Result: Maximum value = {total_value:.2f}")
    return total_value


if __name__ == "__main__":
    values = [60, 100, 120]
    weights = [10, 20, 30]
    capacity = 50
    fractional_knapsack(values, weights, capacity)
