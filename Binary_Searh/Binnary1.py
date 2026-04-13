def binarysearch(arr, targetr, low, high, depth=0):
    if high < low:
        print(f"Step {depth + 1}: range [{low}, {high}] is invalid -> stop")
        return -1

    mid = (high + low) // 2
    print(
        f"Step {depth + 1}: low={low}, high={high}, mid={mid}, mid_value={arr[mid]}"
    )

    if arr[mid] == targetr:
        print(f"Decision: target {targetr} found at index {mid}")
        return mid

    if arr[mid] > targetr:
        print(f"Decision: {arr[mid]} > {targetr}, search left half")
        return binarysearch(arr, targetr, low, mid - 1, depth + 1)

    print(f"Decision: {arr[mid]} < {targetr}, search right half")
    return binarysearch(arr, targetr, mid + 1, high, depth + 1)
    
if __name__ == "__main__":
    arr = [2, 3, 4, 10, 40,45,56,67,78,89,90]
    length = len(arr)
    target = 67
    low = 0
    high = length - 1
    print("Binary Search Trace")
    print("-------------------")
    result = binarysearch(arr, target, low, high)
    if result != -1:
        print("Final Result: Element is present at index", str(result))
    else:
        print("Final Result: Element is not present in array")