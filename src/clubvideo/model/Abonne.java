package clubvideo.model;

import java.time.LocalDate;

/**
 * Modèle représentant un Abonné du Club Vidéo.
 */
public class Abonne {
    private int idAbonne;
    private String nom;
    private String adresse;
    private LocalDate dateAbonnement;
    private LocalDate dateEntree;

    public Abonne() {}

    public Abonne(int idAbonne, String nom, String adresse, LocalDate dateAbonnement, LocalDate dateEntree) {
        this.idAbonne = idAbonne;
        this.nom = nom;
        this.adresse = adresse;
        this.dateAbonnement = dateAbonnement;
        this.dateEntree = dateEntree;
    }

    public int getIdAbonne() { return idAbonne; }
    public void setIdAbonne(int idAbonne) { this.idAbonne = idAbonne; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public LocalDate getDateAbonnement() { return dateAbonnement; }
    public void setDateAbonnement(LocalDate dateAbonnement) { this.dateAbonnement = dateAbonnement; }

    public LocalDate getDateEntree() { return dateEntree; }
    public void setDateEntree(LocalDate dateEntree) { this.dateEntree = dateEntree; }

    @Override
    public String toString() {
        return nom; // Utile pour l'affichage dans des ComboBox par exemple
    }
}
