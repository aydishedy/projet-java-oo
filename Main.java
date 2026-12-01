import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static FindIt application = new FindIt();
    private static int prochainId = 1;

    public static void main(String[] args) {
        int choix;
        do {
            System.out.println("\n===== FINDIT =====");
            System.out.println("1. Ajouter une declaration");
            System.out.println("2. Afficher toutes les declarations");
            System.out.println("3. Rechercher par nom d'objet");
            System.out.println("4. Modifier une declaration");
            System.out.println("5. Supprimer une declaration");
            System.out.println("6. Rechercher des correspondances");
            System.out.println("0. Quitter");
            choix = lireEntier("Votre choix : ");
            switch (choix) {
                case 1: ajouter(); break;
                case 2: application.afficherToutes(); break;
                case 3: System.out.print("Nom de l'objet : "); application.rechercherNom(sc.nextLine()); break;
                case 4: modifier(); break;
                case 5: supprimer(); break;
                case 6: application.rechercherCorrespondances(); break;
                case 0: System.out.println("Au revoir !"); break;
                default: System.out.println("Choix invalide.");
            }
        } while (choix != 0);
    }

    private static void ajouter() {
        System.out.print("Type (Perdu/Trouve) : "); String type = sc.nextLine();
        System.out.print("Nom de l'objet : "); String nom = sc.nextLine();
        System.out.print("Categorie : "); String categorie = sc.nextLine();
        System.out.print("Couleur : "); String couleur = sc.nextLine();
        System.out.print("Lieu : "); String lieu = sc.nextLine();
        System.out.print("Nom de l'etudiant : "); String nomEtudiant = sc.nextLine();
        System.out.print("Email : "); String email = sc.nextLine();
        System.out.print("Matricule : "); String matricule = sc.nextLine();
        System.out.print("Date : "); String date = sc.nextLine();
        Objet o = new Objet(nom, categorie, couleur, lieu);
        Etudiant e = new Etudiant(nomEtudiant, email, matricule);
        Declaration d = new Declaration(prochainId++, type, o, e, date, "En attente");
        application.ajouter(d);
        System.out.println("Declaration ajoutée avec succès !");
    }

    private static void modifier() {
        int id = lireEntier("ID de la declaration : ");
        System.out.print("Nouveau nom : "); String nom = sc.nextLine();
        System.out.print("Nouvelle categorie : "); String categorie = sc.nextLine();
        System.out.print("Nouvelle couleur : "); String couleur = sc.nextLine();
        System.out.print("Nouveau lieu : "); String lieu = sc.nextLine();
        System.out.print("Nouveau statut : "); String statut = sc.nextLine();
        if (application.modifier(id, nom, categorie, couleur, lieu, statut)) System.out.println("Modification réussie.");
        else System.out.println("ID introuvable.");
    }

    private static void supprimer() {
        int id = lireEntier("ID de la declaration à supprimer : ");
        if (application.supprimer(id)) System.out.println("Declaration supprimée.");
        else System.out.println("ID introuvable.");
    }

    private static int lireEntier(String message) {
        while (true) {
            System.out.print(message);
            try { return Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) { System.out.println("Veuillez saisir un nombre."); }
        }
    }
}
