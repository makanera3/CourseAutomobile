
public class VoitureRunnable implements Runnable {

    private Voiture voiture;
    private double distanceCourse;
    private Course course;

    public VoitureRunnable(
            Voiture voiture,
            double distanceCourse,
            Course course) {

        this.voiture = voiture;
        this.distanceCourse = distanceCourse;
        this.course = course;
    }

    @Override
    public void run() {

        while (voiture.getDistanceParcourue()
                < distanceCourse) {

            
            double nouvelleDistance =
                    voiture.getDistanceParcourue()
                    + voiture.getVitesse();

          
            if (nouvelleDistance > distanceCourse) {
                nouvelleDistance = distanceCourse;
            }

           
            voiture.setDistanceParcourue(
                    nouvelleDistance);

           
            System.out.println(
                    "[" + voiture.getNom() + "] "
                    + nouvelleDistance + " / "
                    + distanceCourse + " km");

            if (nouvelleDistance >= distanceCourse) {

                System.out.println(
                        voiture.getNom()
                        + " franchit la ligne d'arrivée !");

                course.enregistrerVoitureArrivee(voiture);

                break;
            }

            try {
                Thread.sleep(500);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                System.out.println(
                        "Course interrompue pour "
                        + voiture.getNom());

                return;
            }
        }
    }
}
