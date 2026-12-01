public class Declaration implements Affichable {
    private int id;
    private String type;
    private Objet objet;
    private Etudiant etudiant;
    private String date;
    private String statut;

    public Declaration(int id, String type, Objet objet, Etudiant etudiant, String date, String statut) {
        this.id = id;
        this.type = type;
        this.objet = objet;
        this.etudiant = etudiant;
        this.date = date;
        this.statut = statut;
    }

    public Declaration(int id, String type, Objet objet, Etudiant etudiant) {
        this(id, type, objet, etudiant, "Non précisée", "En attente");
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Objet getObjet() { return objet; }
    public void setObjet(Objet objet) { this.objet = objet; }
    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    @Override
    public void afficher() {
        System.out.println("\nDéclaration ID : " + id + " | Type : " + type + " | Date : " + date + " | Statut : " + statut);
        objet.afficher();
        etudiant.afficherProfil();
    }
}
