
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Resultat {

    private List<Participation> classement;
    private Participation gagnant;
    private int totalToursSimulation;

    public Resultat(List<Participation> classement,
                    int totalToursSimulation) {
        this.classement = new ArrayList<>(classement);
        this.totalToursSimulation = totalToursSimulation;
        calculerClassement();
    }

    public void calculerClassement() {
        classement.sort(
            Comparator
                .comparingDouble((Participation p) ->
                    p.getDistanceParcourue()
                        / p.getVoiture().getVitesse()
                )
                .thenComparingInt(p -> p.getVoiture().getId())
        );

        if (!classement.isEmpty()) {
            gagnant = classement.get(0);
        }
    }

    public List<Participation> getClassement() {
        return new ArrayList<>(classement);
    }

    public Participation getGagnant() {
        return gagnant;
    }

    public int getTotalToursSimulation() {
        return totalToursSimulation;
    }
}
