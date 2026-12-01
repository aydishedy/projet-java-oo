public class Etudiant extends Personne {
    private String matricule;

    public Etudiant(String nom, String email, String matricule) {
        super(nom, email);
        this.matricule = matricule;
    }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    @Override
    public void afficherProfil() {
        System.out.println("Etudiant : " + getNom() + " | Email : " + getEmail() + " | Matricule : " + matricule);
    }
}
