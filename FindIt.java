import java.util.ArrayList;

public class FindIt {
    private ArrayList<Declaration> declarations = new ArrayList<>();

    public void ajouter(Declaration d) { declarations.add(d); }

    public void afficherToutes() {
        if (declarations.isEmpty()) System.out.println("Aucune déclaration.");
        else for (Declaration d : declarations) d.afficher();
    }

    public Declaration rechercherId(int id) {
        for (Declaration d : declarations) if (d.getId() == id) return d;
        return null;
    }

    public void rechercherNom(String nom) {
        boolean trouve = false;
        for (Declaration d : declarations) {
            if (d.getObjet().getNom().equalsIgnoreCase(nom)) { d.afficher(); trouve = true; }
        }
        if (!trouve) System.out.println("Aucun objet trouvé avec ce nom.");
    }

    public boolean modifier(int id, String nom, String categorie, String couleur, String lieu, String statut) {
        Declaration d = rechercherId(id);
        if (d == null) return false;
        d.getObjet().setNom(nom); d.getObjet().setCategorie(categorie);
        d.getObjet().setCouleur(couleur); d.getObjet().setLieu(lieu); d.setStatut(statut);
        return true;
    }

    public boolean supprimer(int id) {
        Declaration d = rechercherId(id);
        if (d == null) return false;
        declarations.remove(d); return true;
    }

    public void rechercherCorrespondances() {
        boolean trouve = false;
        for (Declaration perdu : declarations) {
            if (!perdu.getType().equalsIgnoreCase("Perdu")) continue;
            for (Declaration trouveD : declarations) {
                if (trouveD.getType().equalsIgnoreCase("Trouve") &&
                    perdu.getObjet().getNom().equalsIgnoreCase(trouveD.getObjet().getNom()) &&
                    perdu.getObjet().getCouleur().equalsIgnoreCase(trouveD.getObjet().getCouleur())) {
                    System.out.println("\nCorrespondance possible :");
                    perdu.afficher(); trouveD.afficher(); trouve = true;
                }
            }
        }
        if (!trouve) System.out.println("Aucune correspondance trouvée pour le moment.");
    }
}
