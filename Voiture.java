
public class Voiture {

    private int id;
    private String nom;
    private String marque;
    private double vitesse;
    private double distanceParcourue = 0;

    public Voiture(int id, String nom, String marque, double vitesse) {
        this.id = id;
        this.nom = nom;
        this.marque = marque;
        this.vitesse = vitesse;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getMarque() {
        return marque;
    }

    public double getVitesse() {
        return vitesse;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
    public double getDistanceParcourue() {
    return distanceParcourue;
}

public void setDistanceParcourue(double distance) {
    this.distanceParcourue = distance;
}

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public void setVitesse(double vitesse) {
        this.vitesse = vitesse;
    }
}

