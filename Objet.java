public class Objet {
    private String nom;
    private String categorie;
    private String couleur;
    private String lieu;

    public Objet(String nom, String categorie, String couleur, String lieu) {
        this.nom = nom;
        this.categorie = categorie;
        this.couleur = couleur;
        this.lieu = lieu;
    }

    public Objet(String nom, String couleur) {
        this(nom, "Non précisée", couleur, "Non précisé");
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }
    public String getCouleur() { return couleur; }
    public void setCouleur(String couleur) { this.couleur = couleur; }
    public String getLieu() { return lieu; }
    public void setLieu(String lieu) { this.lieu = lieu; }

    public void afficher() {
        System.out.println("Objet : " + nom + " | Catégorie : " + categorie + " | Couleur : " + couleur + " | Lieu : " + lieu);
    }
}
