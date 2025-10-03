package TP1;

import java.util.Scanner;

public class exercice1 {
	// la methode pour faire l'addition
    public static int add(int a, int b) {
        return a + b;
    }
 // pour la multiplication
    public static int multipli(int a, int b) {
        return a * b;
    }
 // pour calculer la moyenne avec varargs
    public static double moye(int... valeurs) {
        int total = 0;
        for (int v : valeurs) {
            total += v;
        }
        return (valeurs.length > 0) ? (double) total / valeurs.length : 0;
    }
    public static int maxi(int... valeurs) {
        int max = valeurs[0];
        for (int v : valeurs) {
            if (v > max) {
                max = v;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n ^^MENU PRINCIPAL^^");
            System.out.println("1.Addition de deux entiers");
            System.out.println("2.Multiplication de deux entiers");
            System.out.println("3.Moyenne de plusieurs nombres");
            System.out.println("4.Trouver le plus grand nombre");
            System.out.println("0.Quitter");
            System.out.print("Choisissez une option : ");
            
            choix = sc.nextInt();

            switch (choix) {
                case 1:
                    System.out.print("Entrez deux entiers : ");
                    int a1 = sc.nextInt();
                    int b1 = sc.nextInt();
                    System.out.println("Le résultat = " + add(a1, b1));
                    break;

                case 2:
                    System.out.print("Entrez deux entiers : ");
                    int a2 = sc.nextInt();
                    int b2 = sc.nextInt();
                    System.out.println(" Le résultat = " + multipli(a2, b2));
                    break;

                case 3:
                    System.out.print("Combien de valeurs ? ");
                    int n = sc.nextInt();
                    int[] valeurs = new int[n];
                    for (int i = 0; i < n; i++) {
                        System.out.print("Valeur " + (i + 1) + " : ");
                        valeurs[i] = sc.nextInt();
                    }
                    System.out.println(" Moyenne = " + moye(valeurs));
                    break;

                case 4:
                    System.out.print("Combien de nombres ? ");
                    int m = sc.nextInt();
                    int[] entiers = new int[m];
                    for (int i = 0; i < m; i++) {
                        System.out.print("Nombre " + (i + 1) + " : ");
                        entiers[i] = sc.nextInt();
                    }
                    System.out.println(" Maximum = " + maxi(entiers));
                    break;

                case 0:
                    System.out.println(" ^^Fin du programme^^");
                    break;

                default:
                    System.out.println(" Option n'est pas valide.");
            }

        } while (choix != 0);
        sc.close();
    }
}
