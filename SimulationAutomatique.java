import java.util.Arrays;
import java.util.List;

public class SimulationAutomatique {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("   COURSE AUTOMOBILE");
        System.out.println("   Simulation automatique");
        System.out.println("================================");

        // Création des voitures
        Voiture v1 = new Voiture(1, "Ferrari", "Ferrari", 30);
        Voiture v2 = new Voiture(2, "Mercedes", "Mercedes", 25);
        Voiture v3 = new Voiture(3, "BMW", "BMW", 20);

        // Liste des voitures participantes
        List<Voiture> voitures = Arrays.asList(v1, v2, v3);

        // Création de la course
        Course course = new Course(1, "Grand Prix", 100);

        System.out.println("Départ de la course !");

        // Lancement de la course avec un pool de threads
        course.demarrerCourseAvecPool(voitures, 100);

        System.out.println("La course est terminée !");
        System.out.println("Fin de la simulation.");
    }
}
