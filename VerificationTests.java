import java.util.Arrays;
import java.util.List;

/** Tests deterministes de la version sequentielle. */
public class VerificationTests {
    private static int testsReussis = 0;

    public static void main(String[] args) {
        tester("Creation d'une voiture", VerificationTests::testCreationVoiture);
        tester("Progression", VerificationTests::testProgression);
        tester("Detection de l'arrivee", VerificationTests::testArrivee);
        tester("Validation des donnees", VerificationTests::testValidation);
        tester("Coherence du classement", VerificationTests::testClassement);
        System.out.println("BILAN : " + testsReussis + "/5 tests reussis.");
        if (testsReussis != 5) throw new AssertionError("Au moins un test a echoue.");
    }

    private static void tester(String nom, Runnable test) {
        try {
            test.run();
            testsReussis++;
            System.out.println("[OK] " + nom);
        } catch (Throwable erreur) {
            System.err.println("[ECHEC] " + nom + " : " + erreur.getMessage());
            throw new AssertionError("Echec du test : " + nom, erreur);
        }
    }

    private static void verifier(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void proche(double obtenu, double attendu, String message) {
        if (Math.abs(obtenu - attendu) > 0.000001)
            throw new AssertionError(message + " (obtenu=" + obtenu + ", attendu=" + attendu + ")");
    }

    private static void testCreationVoiture() {
        Voiture v = new Voiture(1, "Ferrari", "SF-24", 12.5);
        verifier(v.getId() == 1, "Identifiant incorrect.");
        verifier("Ferrari".equals(v.getNom()), "Nom incorrect.");
        verifier("SF-24".equals(v.getMarque()), "Marque incorrecte.");
        proche(v.getVitesse(), 12.5, "Vitesse incorrecte.");
        proche(v.getDistanceParcourue(), 0.0, "Distance initiale non nulle.");
    }

    private static void testProgression() {
        Voiture v = new Voiture(2, "Renault", "Alpine", 10.0);
        Participation p = new Participation(v);
        p.avancer(100.0);
        proche(p.getDistanceParcourue(), 10.0, "La distance n'a pas progresse correctement.");
        verifier(p.getNombreTours() == 1, "Le nombre de tours doit valoir 1.");
        verifier(!p.estArrivee(), "La voiture ne doit pas encore etre arrivee.");
    }

    private static void testArrivee() {
        Voiture v = new Voiture(3, "Peugeot", "208", 10.0);
        Participation p = new Participation(v);
        p.avancer(15.0);
        verifier(!p.estArrivee(), "Arrivee detectee trop tot.");
        p.avancer(15.0);
        verifier(p.estArrivee(), "Arrivee non detectee.");
        proche(p.getDistanceParcourue(), 15.0, "La distance doit etre plafonnee a 15.");
    }

    private static void testValidation() {
        Course distanceNulle = new Course(1, "Distance nulle", 0.0);
        distanceNulle.inscrireVoiture(new Voiture(1, "A", "A", 10.0));
        distanceNulle.inscrireVoiture(new Voiture(2, "B", "B", 12.0));
        verifier(!distanceNulle.validerConfiguration(), "Une distance nulle doit etre refusee.");

        Course unParticipant = new Course(2, "Un participant", 100.0);
        unParticipant.inscrireVoiture(new Voiture(3, "C", "C", 10.0));
        verifier(!unParticipant.validerConfiguration(), "Un seul participant doit etre refuse.");

        Course valide = new Course(3, "Course valide", 100.0);
        valide.inscrireVoiture(new Voiture(4, "D", "D", 10.0));
        valide.inscrireVoiture(new Voiture(5, "E", "E", 12.0));
        verifier(valide.validerConfiguration(), "La configuration valide a ete refusee.");
    }

    private static void testClassement() {
        Voiture rapide = new Voiture(10, "Rapide", "R", 10.0);
        Voiture lente = new Voiture(11, "Lente", "L", 5.0);
        Participation pRapide = new Participation(rapide);
        Participation pLente = new Participation(lente);
        pRapide.avancer(100.0);
        pRapide.avancer(100.0); // 20 / 10 = 2
        pLente.avancer(100.0);  // 5 / 5 = 1

        Resultat resultat = new Resultat(Arrays.asList(pRapide, pLente), 2);
        List<Participation> classement = resultat.getClassement();
        verifier(classement.size() == 2, "Le classement doit contenir deux voitures.");
        verifier(classement.get(0).getVoiture().getId() == 11,
                "La voiture au temps theorique le plus faible doit etre premiere.");
        verifier(classement.get(1).getVoiture().getId() == 10,
                "La voiture Rapide doit etre deuxieme.");
        verifier(resultat.getGagnant() != null
                && resultat.getGagnant().getVoiture().getId() == 11,
                "Le gagnant ne correspond pas a la premiere place.");
    }
}
