public class TestClient {
    public static void main(String[] args) {
        Client[] clients = {
            new Client("Standard"),
            new Client("Fidele"),
            new Client("Premium"),
            new Client("premium"),
            new Client("  fidele  "),
            new Client("Inconnu")
        };

        for (Client client : clients) {
            System.out.println("Type : '" + client.getTypeClient()
                    + "', taux : " + client.determinerTauxRemise() + " %");
        }
    }
}
