
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Classement {

    private List<Voiture> classement = new ArrayList<>();
    private Set<Integer> voituresEnregistrees = new HashSet<>();

    public synchronized void enregistrer(Voiture voiture) {

        if (!voituresEnregistrees.contains(voiture.getId())) {

            voituresEnregistrees.add(voiture.getId());
            classement.add(voiture);

            System.out.println(
                voiture.getNom() + " est enregistrée dans le classement."
            );
        }
    }

    public synchronized void afficherClassement() {

        System.out.println("           ");

        for (int i = 0; i < classement.size(); i++) {
            System.out.println(
                (i + 1) + ". " + classement.get(i).getNom()
            );
        }
    }
}

