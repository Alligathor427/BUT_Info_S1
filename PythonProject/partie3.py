import time


def reste(x, y):
    while x >= y:
        x = x - y
    return x


def comparer_methodes(a, b, c):
    # Test avec la fonction reste()
    t0 = time.perf_counter()
    r1 = reste(a ** b, c)
    t1 = time.perf_counter()

    # Test avec l'opérateur %
    t2 = time.perf_counter()
    r2 = (a ** b) % c
    t3 = time.perf_counter()

    print(f"--- Test avec ({a}**{b}, {c}) ---")
    print(f"reste() : {t1 - t0:.6f} s (Reste : {r1})")
    print(f"%       : {t3 - t2:.6f} s (Reste : {r2})\n")


comparer_methodes(3, 10, 10)  # 3^10 = 59 049 (environ 5 900 soustractions)
comparer_methodes(3, 15, 10)  # 3^15 = 14 348 907 (1,4 million de soustractions)
comparer_methodes(3, 18, 10)  # 3^18 = 387 420 489 (38 millions de soustractions -> plusieurs secondes !)
