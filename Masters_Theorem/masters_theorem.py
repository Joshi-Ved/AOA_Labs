import math


def masters_theorem(a, b, k, p=0.0):
    print("Master's Theorem Analysis")
    print("-------------------------")
    print(f"Recurrence: T(n) = {a}T(n/{b}) + Theta(n^{k} (log n)^{p})")

    log_b_a = math.log(a, b)
    eps = 1e-9

    print(f"log_b(a) = log_{b}({a}) = {log_b_a:.4f}")

    if k < log_b_a - eps:
        print("Case 1: f(n) is polynomially smaller than n^(log_b(a))")
        print(f"Final Result: T(n) = Theta(n^{log_b_a:.4f})")
        return

    if abs(k - log_b_a) <= eps:
        print("Case 2: f(n) matches n^(log_b(a)) up to log factors")
        if abs(p + 1.0) <= eps:
            print(f"Final Result: T(n) = Theta(n^{k} log log n)")
        else:
            print(f"Final Result: T(n) = Theta(n^{k} (log n)^{p + 1})")
        return

    print("Case 3: f(n) is polynomially larger than n^(log_b(a))")
    print(f"Final Result: T(n) = Theta(n^{k} (log n)^{p})")
    print("(Assuming regularity condition holds)")


if __name__ == "__main__":
    masters_theorem(a=2, b=2, k=1)
    print()
    masters_theorem(a=2, b=2, k=2)
