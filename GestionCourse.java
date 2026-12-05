
import java.util.LinkedHashMap;
import java.util.Map;

public class GestionCourse {

    private Map<Integer, Voiture> voitures;

    private Course courseCourante;

    private Resultat dernierResultat;

    public GestionCourse() {
        voitures = new LinkedHashMap<>();
    }

    public boolean ajouterVoiture(Voiture voiture) {

        if (voitures.containsKey(voiture.getId())) {
            return false;
        }

        voitures.put(voiture.getId(), voiture);
        return true;
    }

    public Voiture rechercherVoiture(int id) {
        return voitures.get(id);
    }

    public boolean supprimerVoiture(int id) {
        return voitures.remove(id) != null;
    }

    public void creerCourse(Course course) {
        courseCourante = course;
    }

    public Course getCourseCourante() {
        return courseCourante;
    }

    public Resultat getDernierResultat() {
        return dernierResultat;
    }

    public void demarrerCourse() {

        if (courseCourante != null) {

           
            courseCourante.demarrer();

            dernierResultat = new Resultat(
                courseCourante.getParticipants(),
                courseCourante.getTotalToursSimulation()
            );
        }
    }
}

