public class TestProduit {
    public static void main(String[] args) {
        Produit cahier = new Produit("Cahier", 1500, 4);
        Produit stylo = new Produit("Stylo", 500, 10);

        System.out.println("=== Etat initial ===");
        afficherProduit(cahier);
        afficherProduit(stylo);

        // Modification du premier objet : changement de quantite.
        cahier.setQuantite(6);

        // Modification du deuxieme objet : changement du prix unitaire.
        stylo.setPrixUnitaire(600);

        System.out.println("=== Apres modification ===");
        afficherProduit(cahier);
        afficherProduit(stylo);
    }

    private static void afficherProduit(Produit produit) {
        System.out.println("Produit : " + produit.getNom());
        System.out.println("Prix unitaire : " + produit.getPrixUnitaire());
        System.out.println("Quantite : " + produit.getQuantite());
        System.out.println("Montant : " + produit.calculerMontant());
        System.out.println();
    }
}
