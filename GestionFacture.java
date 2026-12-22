public class GestionFacture {

    public static void main(String[] args) {
        if (args.length != 4) {
            System.out.println("Erreur : fournissez le nom du produit, le prix, la quantite et le type de client.");
            System.out.println("Exemple : java GestionFacture \"Ordinateur portable\" 150000 2 premium");
            return;
        }

        String nom = args[0].trim();
        double prix = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);
        String typeClient = args[3];

        if (!verifierDonnees(nom, prix, quantite, typeClient)) {
            return;
        }

        Produit produit = new Produit(nom, prix, quantite);
        Client client = new Client(typeClient);
        Facture facture = new Facture(client, produit);
        afficherFacture(facture);
    }

    public static boolean verifierDonnees(String nom, double prix,
                                          int quantite, String typeClient) {
        boolean valide = true;
        Client client = new Client(typeClient);

        if (nom.isEmpty()) {
            System.out.println("Erreur : le nom du produit ne peut pas etre vide.");
            valide = false;
        }
        if (prix <= 0) {
            System.out.println("Erreur : le prix unitaire doit etre strictement positif.");
            valide = false;
        }
        if (quantite <= 0) {
            System.out.println("Erreur : la quantite doit etre strictement positive.");
            valide = false;
        }
        if (client.determinerTauxRemise() == -1) {
            System.out.println("Erreur : type de client inconnu. Choisissez Standard, Fidele ou Premium.");
            valide = false;
        }
        return valide;
    }

    public static void afficherFacture(Facture facture) {
        Produit produit = facture.getProduit();
        Client client = facture.getClient();

        System.out.println("FACTURE :");
        System.out.println("Produit : " + produit.getNom());
        System.out.println("Prix unitaire : " + produit.getPrixUnitaire() + " FCFA");
        System.out.println("Quantite : " + produit.getQuantite());
        System.out.println("Type de client : " + client.getTypeClient());
        System.out.println("Montant initial : " + facture.calculerMontantInitial() + " FCFA");
        System.out.println("Taux de remise commerciale : "
                + facture.determinerTauxRemiseCommerciale() + " %");
        System.out.println("Montant de la remise commerciale : "
                + facture.calculerRemiseCommerciale() + " FCFA");
        System.out.println("Taux de remise client : "
                + client.determinerTauxRemise() + " %");
        System.out.println("Montant de la remise client : "
                + facture.calculerRemiseClient() + " FCFA");
        System.out.println("Total des remises : " + facture.calculerTotalRemises() + " FCFA");
        System.out.println("Montant final a payer : " + facture.calculerMontantFinal() + " FCFA");
    }
}
