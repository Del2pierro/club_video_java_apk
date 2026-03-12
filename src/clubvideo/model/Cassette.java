package clubvideo.model;

/**
 * Modèle représentant une Cassette (film) dans le stock.
 */
public class Cassette {
    private int idCassette;
    private String titre;
    private String auteur;
    private int duree;
    private double prix;
    private String categorie;

    public Cassette() {}

    public Cassette(int idCassette, String titre, String auteur, int duree, double prix, String categorie) {
        this.idCassette = idCassette;
        this.titre = titre;
        this.auteur = auteur;
        this.duree = duree;
        this.prix = prix;
        this.categorie = categorie;
    }

    public int getIdCassette() { return idCassette; }
    public void setIdCassette(int idCassette) { this.idCassette = idCassette; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getAuteur() { return auteur; }
    public void setAuteur(String auteur) { this.auteur = auteur; }

    public int getDuree() { return duree; }
    public void setDuree(int duree) { this.duree = duree; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    @Override
    public String toString() {
        return titre;
    }
}
