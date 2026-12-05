
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Course {

    private int id;
    private String nom;
    private double distanceTotale;
    private List<Participation> participants;
    private int totalToursSimulation;
    private boolean terminee;

    private List<Voiture> classementConcurrent;

    public Course(int id, String nom, double distanceTotale) {
        this.id = id;
        this.nom = nom;
        this.distanceTotale = distanceTotale;
        this.participants = new ArrayList<>();
        this.totalToursSimulation = 0;
        this.terminee = false;
        this.classementConcurrent = new ArrayList<>();
    }

    public boolean inscrireVoiture(Voiture voiture) {
        for (Participation p : participants) {
            if (p.getVoiture().getId() == voiture.getId()) {
                return false;
            }
        }

        participants.add(new Participation(voiture));
        return true;
    }

    public boolean validerConfiguration() {
        return participants.size() >= 2
                && distanceTotale > 0;
    }

    public void demarrer() {
        if (!validerConfiguration()) {
            System.out.println("Configuration invalide.");
            return;
        }

        while (!estTerminee()) {
            simulerTour();
        }

        terminee = true;
    }

    public void simulerTour() {
        totalToursSimulation++;

        for (Participation p : participants) {
            if (!p.estArrivee()) {
                p.avancer(distanceTotale);
            }
        }
    }

    public boolean estTerminee() {
        for (Participation p : participants) {
            if (!p.estArrivee()) {
                return false;
            }
        }

        return !participants.isEmpty();
    }

    public List<Participation> getParticipants() {
        return new ArrayList<>(participants);
    }

    public int getTotalToursSimulation() {
        return totalToursSimulation;
    }

    public boolean isTerminee() {
        return terminee;
    }

    public synchronized void enregistrerVoitureArrivee(
            Voiture voiture) {

        for (Voiture v : classementConcurrent) {
            if (v.getId() == voiture.getId()) {
                return;
            }
        }

        classementConcurrent.add(voiture);

        System.out.println(
                voiture.getNom()
                + " est enregistrée dans le classement."
        );
    }

    public synchronized List<Voiture> getClassementConcurrent() {
        return new ArrayList<>(classementConcurrent);
    }

    public synchronized void afficherClassementConcurrent() {

        System.out.println("Classement final :");

        for (int i = 0; i < classementConcurrent.size(); i++) {
            System.out.println(
                    (i + 1) + ". "
                    + classementConcurrent.get(i).getNom()
            );
        }
    }

    public void demarrerCourseConcurrente(
            List<Voiture> voitures,
            double distanceCourse) {

        synchronized (this) {
            classementConcurrent.clear();
        }

        List<Thread> threads = new ArrayList<>();

      
        for (Voiture voiture : voitures) {

            voiture.setDistanceParcourue(0);

            VoitureRunnable tache =
                    new VoitureRunnable(
                            voiture,
                            distanceCourse,
                            this
                    );

            Thread thread = new Thread(tache);

            threads.add(thread);
            thread.start();
        }

       
        boolean interruption = false;

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                interruption = true;
            }
        }

        
        afficherClassementConcurrent();

        if (interruption) {
            Thread.currentThread().interrupt();
        }
    }
    
public void demarrerCourseAvecPool(
        List<Voiture> voitures,
        double distanceCourse) {

    ExecutorService pool = Executors.newFixedThreadPool(3);

    synchronized (this) {
        classementConcurrent.clear();
    }


    for (Voiture voiture : voitures) {

        voiture.setDistanceParcourue(0);

        VoitureRunnable tache =
                new VoitureRunnable(
                        voiture,
                        distanceCourse,
                        this
                );

        pool.submit(tache);
    }

    
    pool.shutdown();

    try {

        
        while (!pool.awaitTermination(1, TimeUnit.DAYS)) {
            
        }

        
        afficherClassementConcurrent();

    } catch (InterruptedException e) {

        
        pool.shutdownNow();

        Thread.currentThread().interrupt();

        System.out.println("Attente de la course interrompue.");
    }
}

}
