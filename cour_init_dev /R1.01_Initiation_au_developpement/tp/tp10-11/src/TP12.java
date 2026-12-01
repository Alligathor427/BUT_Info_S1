import java.awt.*;

public class TP12 {
    static int annee = 1970;
    static int mois = 1;
    static int jour = 1;


    public static void main(String[] args) {
        int jour_du_premier = 3; // Jeudi 1er janvier 1970 par défaut

        if (args.length > 0) {
            demnde_de_la_date(args[0]);
            int day_sins = calculerJours(1970, annee, mois, 1);
            System.out.println("Nombre de jours écoulés : " + day_sins);
            jour_du_premier = jour_de_la_semaine(day_sins);
            System.out.println("jour de la semaine  : " + jour_du_premier);
        } else {
            return;
        }

        // Grille des 42 cases (7 colonnes x 6 lignes)
        int[][] liste_cases = new int[42][2];
        int index = 0;
        for (int y = 55; y >= 5; y -= 10) {
            for (int i = 5; i <= 65; i += 10) {
                liste_cases[index][0] = i;
                liste_cases[index][1] = y;
                index += 1;
            }
        }

        int[] joursParMois = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (estBissextile(annee)) {
            joursParMois[1] = 29;
        }
        StdDraw.setScale(0.0, 70.0);
        int numeroJour = 1;
        for (int iter = jour_du_premier; iter < jour_du_premier + joursParMois[mois - 1]; iter++) {
            StdDraw.setPenColor(Color.BLACK);
            StdDraw.filledRectangle(liste_cases[iter][0], liste_cases[iter][1], 4.3, 4.3);
            StdDraw.setPenColor(Color.BLUE);
            StdDraw.filledRectangle(liste_cases[iter][0], liste_cases[iter][1], 4, 4);

            // Changement de couleur et affichage du numéro du jour
            StdDraw.setPenColor(Color.BLACK);
            StdDraw.text(liste_cases[iter][0], liste_cases[iter][1], String.valueOf(numeroJour));

            // Bonus : entourer la date choisie d'un cercle
            if (numeroJour == jour) {
                StdDraw.setPenColor(Color.BLACK);
                StdDraw.filledRectangle(liste_cases[iter][0], liste_cases[iter][1], 4.3, 4.3);
                StdDraw.setPenColor(Color.RED);
                StdDraw.filledRectangle(liste_cases[iter][0], liste_cases[iter][1], 4, 4);
                StdDraw.setPenColor(Color.BLACK);
                StdDraw.text(liste_cases[iter][0], liste_cases[iter][1], String.valueOf(numeroJour));
            }

            numeroJour++;
        }

        String [] liste_jour_de_la_semaine_en_string = { "lundi" ,"mardi"  , "mercredi" ,"jeudi " , "vendredi" , "samedi" , "dimanche " };
        int dy=0 ;
        for (int i = 5  ; i <=65 ; i+= 10 ) {
            StdDraw.setPenColor(Color.BLACK);
            StdDraw.filledRectangle(i, 65, 4.3, 4.3);
            StdDraw.setPenColor(Color.GREEN);
            StdDraw.filledRectangle(i, 65, 4, 4);

            // Changement de couleur et affichage du numéro du jour
            StdDraw.setPenColor(Color.BLACK);
            StdDraw.text(i, 65, liste_jour_de_la_semaine_en_string[dy]);
            dy += 1 ;
        }
        StdDraw.show();
    }

    public static void demnde_de_la_date(String date) {
        String[] ymd = date.trim().split("-");
        annee = Integer.valueOf(ymd[0]);
        mois = Integer.valueOf(ymd[1]);
        jour = Integer.valueOf(ymd[2]);
    }
    public static int jour_de_la_semaine(int nbrj) {
        int[] liste_day = {3, 4, 5, 6, 0, 1, 2};
        return liste_day[(int) (nbrj % 7)];
    }

    public static int calculerJours(int anneeDepart, int annee, int mois, int jour) {
        int totalJours = 0;

        // 1. Ajouter les jours des années complètes écoulées depuis anneeDepart (1970)
        for (int a = anneeDepart; a < annee; a++) {
            totalJours += estBissextile(a) ? 366 : 365;
        }

        // 2. Ajouter les jours des mois complets de l'année en cours
        int[] joursParMois = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (estBissextile(annee)) {
            joursParMois[1] = 29; // Février passe à 29 jours
        }

        for (int m = 0; m < mois - 1; m++) {
            totalJours += joursParMois[m];
        }

        // 3. Ajouter les jours du mois en cours (on retire 1 car le 1er janvier 1970 = jour 0)
        totalJours += (jour - 1);

        return totalJours;
    }

    public static boolean estBissextile(int annee) {
        return (annee % 4 == 0 && annee % 100 != 0) || (annee % 400 == 0);
    }

}





