public class GestionFacture {
 public static void main(String[]args) {
  String nom_produit = args[0];
  double prix_unitaire = Double.parseDouble(args[1]);
  int quantite = Integer.parseInt(args[2]);
  double montant_totale = prix_unitaire*quantite;
        String type = args[3];
        double tauxRemise = 0;

        switch (type) {
            case "Standard":
                tauxRemise = 0.0;
                break;
            case "Fidele":
                tauxRemise = 0.05;
                break;
            case "Premium":
                tauxRemise = 0.10;
                break;
            default:
                System.out.println("Type de client inconnu.");
                return;
        }
        double montant_remise = montant_totale*tauxRemise;
        System.out.println("Type de client : " + type);
        System.out.println("Taux de remise : " + (tauxRemise * 100) + " %");
  System.out.println("FACTURE :");
  System.out.println("Produit :"+nom_produit);
  System.out.println("Prix Unitaire :"+prix_unitaire);
  System.out.println("Quantité :"+quantite);
  System.out.println("Montant totale de la remise :"+montant_remise);
  System.out.println("Montant totale a payer :"+(montant_totale-montant_remise));
 }
}
   
    