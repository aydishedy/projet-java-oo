public class Administrateur extends Personne {
    public Administrateur(String nom, String email) {
        super(nom, email);
    }

    @Override
    public void afficherProfil() {
        System.out.println("Administrateur : " + getNom() + " | Email : " + getEmail());
    }
}
