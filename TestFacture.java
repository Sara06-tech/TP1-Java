public class TestFacture {
    public static void main(String[] args) {
        Produit produit1 = new Produit("Sac", 25000, 2);
        Client client1 = new Client("Fidele");
        Facture facture1 = new Facture(client1, produit1);

        Produit produit2 = new Produit("Stylo", 500, 10);
        Client client2 = new Client("Premium");
        Facture facture2 = new Facture(client2, produit2);

        System.out.println("=== Facture 1 avant modification ===");
        afficherMontants(facture1);
        System.out.println("=== Facture 2 ===");
        afficherMontants(facture2);

        produit1.setQuantite(3);
        System.out.println("=== Facture 1 apres changement de quantite ===");
        afficherMontants(facture1);
        System.out.println("=== Facture 2 apres modification de l'autre produit ===");
        afficherMontants(facture2);
    }

    private static void afficherMontants(Facture facture) {
        System.out.println("Produit : " + facture.getProduit().getNom());
        System.out.println("Client : " + facture.getClient().getTypeClient());
        System.out.println("Montant initial : " + facture.calculerMontantInitial() + " FCFA");
        System.out.println("Taux remise commerciale : "
                + facture.determinerTauxRemiseCommerciale() + " %");
        System.out.println("Remise commerciale : " + facture.calculerRemiseCommerciale() + " FCFA");
        System.out.println("Taux remise client : "
                + facture.getClient().determinerTauxRemise() + " %");
        System.out.println("Remise client : " + facture.calculerRemiseClient() + " FCFA");
        System.out.println("Total des remises : " + facture.calculerTotalRemises() + " FCFA");
        System.out.println("Montant final : " + facture.calculerMontantFinal() + " FCFA");
        System.out.println();
    }
}
