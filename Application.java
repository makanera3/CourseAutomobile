
import java.util.Scanner;

public class Application {

    public static void main(String[] args) {

        GestionCourse gestion = new GestionCourse();

        Scanner scanner = new Scanner(System.in);

        int choix;

        do {
            afficherMenu();

            System.out.print("Votre choix : ");
            choix = scanner.nextInt();

            switch (choix) {

                case 1:
                    System.out.println("Ajouter une voiture");
                    break;

                case 2:
                    System.out.println("Afficher les voitures");
                    break;

                case 3:
                    System.out.println("Rechercher une voiture");
                    break;

                case 4:
                    System.out.println("Modifier une voiture");
                    break;

                case 5:
                    System.out.println("Supprimer une voiture");
                    break;

                case 6:
                    System.out.println("Creer une course");
                    break;

                case 7:
                    System.out.println("Demarrer une course");
                    break;

                case 8:
                    System.out.println("Consulter les resultats");
                    break;

                case 0:
                    System.out.println("Simulation terminee.");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);

        scanner.close();
    }

    public static void afficherMenu() {

        System.out.println("=========================================");
        System.out.println("     GESTION DE COURSES AUTOMOBILES");
        System.out.println("=========================================");
        System.out.println("1. Ajouter une voiture");
        System.out.println("2. Afficher les voitures");
        System.out.println("3. Rechercher une voiture");
        System.out.println("4. Modifier une voiture");
        System.out.println("5. Supprimer une voiture");
        System.out.println("6. Creer et configurer une course");
        System.out.println("7. Demarrer une course");
        System.out.println("8. Consulter les resultats");
        System.out.println("0. Quitter");
        System.out.println("=========================================");
    }
}
