def linearsearch(arr, target):
    skipped = 0
    checkpoint = len(arr) // 2

    for index in range(len(arr)):
        value = arr[index]
        should_log = index < 3 or index == checkpoint or index == len(arr) - 1 or value == target

        if should_log:
            if skipped > 0:
                print(f"... skipped {skipped} intermediate checks ...")
                skipped = 0
            print(f"Check index {index}: value={value}")
        else:
            skipped += 1

        if value == target:
            print(f"Decision: target {target} found at index {index}")
            return index

    if skipped > 0:
        print(f"... skipped {skipped} intermediate checks ...")

    print(f"Decision: target {target} not found")
    return -1

if __name__ == "__main__":
    arr = [2, 3, 4, 10, 40, 45, 56, 67, 78, 89, 90]
    target = 56
    print("Linear Search Trace")
    print("-------------------")
    result = linearsearch(arr, target)
    if result != -1:
        print("Final Result: Element is present at index", str(result))
    else:
        print("Final Result: Element is not present in array")