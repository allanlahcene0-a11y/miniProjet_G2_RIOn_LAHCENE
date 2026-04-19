public class Main {
    public static void main(String[] args) {

        GestionnaireCompagnie g = new GestionnaireCompagnie();
        g.importerVols("src/main/resources/Vols.csv");

        Passager p = new Passager("P001", "Martin", "Lucas", "Paris", "06000000", "PA1234");

        Vol volTest = new Vol("V100", "2025-01-02 08h00", "Rome");

        p.reserverVol(volTest, "R001");

        System.out.println(p.obtenirInfos());
        System.out.println("Réservations : " + p.getReservations().size());
    }
}
