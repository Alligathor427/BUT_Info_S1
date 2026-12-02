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




def puissance (a,b,c ):
    res = 1
    for i in range (b):
        res = ( res * a ) % c
        return res





# algo d'exponances rapide
# exemple sur 7 ** 100
# on coup le probléme en deux ave 7**50 et 7**50
# on refait ainsi de suite 7 **25 et 7 **25 7 **25 7 **25
# jusqa arrivée a des puissance simple
# et on remonte en faisant les modulot deppuis le bas de l'arbre jusq'a la racine ( le nbr d'etage de l'arbre est log2(puissance ) 100--> 6
# on le code ainsi recurivement

def exp_rapide(a, b, c):
    if b == 0:
        return 1 % c


    demi = exp_rapide(a, b // 2, c)

    # Si b est pair : (a^(b/2))^2 mod c
    if b % 2 == 0:
        return (demi * demi) % c
    # Si b est impair : a * (a^(b//2))^2 mod c
    else:
        return (a * demi * demi) % c




import sys

# Afficher la limite actuelle (par défaut : 1000)
print(sys.getrecursionlimit())

# Repousser la limite à 10 000 appels
sys.setrecursionlimit(10000)


# --- Test de performance ---
a, b, c = (7, 10**100 , 83 )
debut = time.perf_counter()
res = exp_rapide(a, b, c)
fin = time.perf_counter()

print(f"({a}**{b}) % {c} = {res}")
print(f"Temps d'exécution : {fin - debut:.8f} secondes")


