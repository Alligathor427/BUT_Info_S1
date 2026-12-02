import java.util.Random;
import java.util.Scanner;
public class TD11 {
    public static void main (String[] args){
        int [] liste = makeArray(10 ) ;
        for (int i = 0 ; i < liste.length ; i++ ){
        System.out.println(liste[i]);}
        System.out.println(" donner un chiffre" ) ;
        Scanner mon_scanner = new Scanner(System.in);
        int chiffre  = Integer.valueOf(mon_scanner.next());
        System.out.println(" indice de l'élement dans le tableau " + indice_tableau_non_triée(liste , chiffre )) ;
        String[] nom = {"Lovelace", "Dupont", "Gallois", "Nobel", "Arendt"};
        String[] prenom = {"Ada", "Jean", "Evariste", "Alfred", "Hannah"};
        int[] age = {19, 21, 18, 20, 20};
        double[] notes_maths = {19.5, 12.5, 20, 7.5, 13};
        double[] notes_philo = {15, 8, 11, 12, 20};

        // 1. Recherche d'une personne par son nom ("Dupont")
        System.out.println("--- Recherche par nom : Dupont ---");
        int indiceNom = rechercher(nom, "Dupont");
        afficherInfos(indiceNom, nom, prenom, age, notes_maths, notes_philo);

        // 2. Recherche d'une personne par son prénom ("Ada")
        System.out.println("--- Recherche par prénom : Ada ---");
        int indicePrenom = rechercher(prenom, "Ada");
        afficherInfos(indicePrenom, nom, prenom, age, notes_maths, notes_philo);

        System.out.println("--- Recherche Dico  ---");

        System.out.println( rechercheDichotomique(makeArray(1000 ) , chiffre ));

        System.out.println("--- Recherche interpolée ---");

        System.out.println( rechercheInterpolee(makeArray(1000 ) , chiffre ));

    }
    public static int rechercher(String[] tableau, String cible) {
        for (int i = 0; i < tableau.length; i++) {
            if (tableau[i].equals(cible)) {
                return i; // On a trouvé la personne à l'indice i
            }
        }
        return -1; // Aucune correspondance trouvée
    }

    // Fonction qui affiche toutes les informations d'une personne à partir de son indice
    public static void afficherInfos(int index, String[] nom, String[] prenom, int[] age, double[] notes_maths, double[] notes_philo) {
        if (index != -1) {
            System.out.println("Personne trouvée :");
            System.out.println(" - Nom : " + nom[index]);
            System.out.println(" - Prénom : " + prenom[index]);
            System.out.println(" - Âge : " + age[index] + " ans");
            System.out.println(" - Note Maths : " + notes_maths[index]);
            System.out.println(" - Note Philo : " + notes_philo[index]);
            System.out.println();
        } else {
            System.out.println("Personne introuvable.\n");
        }
    }

    public static int indice_tableau_non_triée (int [] liste_non_trie , int chiffre_cherche){
        System.out.println(chiffre_cherche);
        for (int i = 0 ; i < liste_non_trie.length ; i++ ){
            System.out.println(liste_non_trie[i]);
            if (liste_non_trie[i] == chiffre_cherche  ){
                return i ;
            }
        }
        return -1 ;
    }
    /* Code autre (class Truc, etc.) */
    public static int [] makeArray(int size) {
        Random r = new Random();
        int current_value = 1;
        if (size <= 0)
            size = 10;
        int [] result = new int[size];
        for (int i=0; i<result.length; ++i) {
            current_value += 1 + r.nextInt(3);
            result[i] = current_value;
        }
        return result;
    }
    // 1. Recherche dichotomique (renvoie l'indice de la cible, ou -1 si absente)
    public static int rechercheDichotomique(int[] tab, int cible) {
        int debut = 0;
        int fin = tab.length - 1;

        while (debut <= fin) {
            int milieu = debut + (fin - debut) / 2;

            if (tab[milieu] == cible) {
                return milieu; // Élément trouvé
            } else if (tab[milieu] < cible) {
                debut = milieu + 1; // On cherche dans la moitié droite
            } else {
                fin = milieu - 1; // On cherche dans la moitié gauche
            }
        }
        return -1; // Élément introuvable
    }

    // 2. Recherche interpolée (renvoie l'indice de la cible, ou -1 si absente)
    public static int rechercheInterpolee(int[] tab, int cible) {
        int debut = 0;
        int fin = tab.length - 1;

        // La cible doit être comprise entre les bornes du sous-tableau actuel
        while (debut <= fin && cible >= tab[debut] && cible <= tab[fin]) {
            // Cas particulier : si toutes les valeurs restantes sont identiques (évite la division par 0)
            if (tab[debut] == tab[fin]) {
                if (tab[debut] == cible) {
                    return debut;
                }
                return -1;
            }

            // Estimation proportionnelle de la position de la cible
            int pos = debut + ((cible - tab[debut]) * (fin - debut)) / (tab[fin] - tab[debut]);

            if (tab[pos] == cible) {
                return pos; // Élément trouvé
            } else if (tab[pos] < cible) {
                debut = pos + 1; // On cherche à droite de pos
            } else {
                fin = pos - 1; // On cherche à gauche de pos
            }
        }
        return -1; // Élément introuvable
    }

}
