
public class Participation {

    private Voiture voiture;
    private double distanceParcourue;
    private int nombreTours;
    private boolean estArrivee;

    public Participation(Voiture voiture) {
        this.voiture = voiture;
        this.distanceParcourue = 0;
        this.nombreTours = 0;
        this.estArrivee = false;
    }

    public void avancer(double distanceCourse) {
        if (!estArrivee) {
            distanceParcourue += voiture.getVitesse();
            nombreTours++;

            verifierArrivee(distanceCourse);
        }
    }

    public boolean verifierArrivee(double distanceCourse) {
        if (distanceParcourue >= distanceCourse) {
            distanceParcourue = distanceCourse;
            estArrivee = true;
        }

        return estArrivee;
    }

    public double getDistanceParcourue() {
        return distanceParcourue;
    }

    public int getNombreTours() {
        return nombreTours;
    }

    public boolean estArrivee() {
        return estArrivee;
    }

    public Voiture getVoiture() {
        return voiture;
    }
}

