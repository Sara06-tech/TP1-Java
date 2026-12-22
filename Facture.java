public class Facture {
    private Client client;
    private Produit produit;

    public Facture(Client client, Produit produit) {
        this.client = client;
        this.produit = produit;
    }

    public Client getClient() {
        return client;
    }

    public Produit getProduit() {
        return produit;
    }

    public double calculerMontantInitial() {
        return produit.calculerMontant();
    }

    public double determinerTauxRemiseCommerciale() {
        double montant = calculerMontantInitial();
        if (montant < 25000) {
            return 0;
        } else if (montant < 50000) {
            return 5;
        } else if (montant < 100000) {
            return 10;
        }
        return 15;
    }

    public double calculerRemiseCommerciale() {
        return calculerMontantInitial() * determinerTauxRemiseCommerciale() / 100;
    }

    public double calculerRemiseClient() {
        return calculerMontantInitial() * client.determinerTauxRemise() / 100;
    }

    public double calculerTotalRemises() {
        return calculerRemiseCommerciale() + calculerRemiseClient();
    }

    public double calculerMontantFinal() {
        return calculerMontantInitial() - calculerTotalRemises();
    }
}
