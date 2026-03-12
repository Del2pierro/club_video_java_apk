package clubvideo.model;

import java.time.LocalDate;

/**
 * Modèle représentant une Location d'une cassette par un abonné.
 */
public class Location {
    private int idLocation;
    private int idAbonne;
    private int idCassette;
    private LocalDate dateLocation;
    private LocalDate dateRetour;
    
    // Champs supplémentaires pour l'affichage UI
    private String nomAbonne;
    private String titreCassette;

    public Location() {}

    public Location(int idLocation, int idAbonne, int idCassette, LocalDate dateLocation, LocalDate dateRetour) {
        this.idLocation = idLocation;
        this.idAbonne = idAbonne;
        this.idCassette = idCassette;
        this.dateLocation = dateLocation;
        this.dateRetour = dateRetour;
    }

    public int getIdLocation() { return idLocation; }
    public void setIdLocation(int idLocation) { this.idLocation = idLocation; }

    public int getIdAbonne() { return idAbonne; }
    public void setIdAbonne(int idAbonne) { this.idAbonne = idAbonne; }

    public int getIdCassette() { return idCassette; }
    public void setIdCassette(int idCassette) { this.idCassette = idCassette; }

    public LocalDate getDateLocation() { return dateLocation; }
    public void setDateLocation(LocalDate dateLocation) { this.dateLocation = dateLocation; }

    public LocalDate getDateRetour() { return dateRetour; }
    public void setDateRetour(LocalDate dateRetour) { this.dateRetour = dateRetour; }

    public String getNomAbonne() { return nomAbonne; }
    public void setNomAbonne(String nomAbonne) { this.nomAbonne = nomAbonne; }

    public String getTitreCassette() { return titreCassette; }
    public void setTitreCassette(String titreCassette) { this.titreCassette = titreCassette; }
}
