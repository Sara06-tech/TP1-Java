public class TypeClient {
    public static void main(String[] args) {
        System.out.println("Veuillez renseigner le type de client: Standard, Fidèle ou Premium");
        String type = args[0];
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

        System.out.println("Type de client : " + type);
        System.out.println("Taux de remise : " + (tauxRemise * 100) + " %");
    }
}