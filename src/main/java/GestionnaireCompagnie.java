import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestionnaireCompagnie {

    private List<Vol> vols;

    public GestionnaireCompagnie() {
        vols = new ArrayList<>();
    }

    public List<Vol> getVols() {
        return vols;
    }

    public void importerVols(String fichier) {
        try (BufferedReader br = new BufferedReader(new FileReader(fichier))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                String[] t = ligne.split(";");
                if (t.length == 3) {
                    Vol v = new Vol(t[0], t[1], t[2]);
                    vols.add(v);
                }
            }
        } catch (Exception e) {
            System.out.println("Problème de lecture du fichier.");
        }
    }

    public void enregistrerReservations(String fichier, List<Passager> passagers) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichier, true))) {
            for (Passager p : passagers) {
                for (Reservation r : p.getReservations()) {
                    bw.write(p.getCodeId() + ";" + r.getCodeReservation() + ";" + r.getCodeVol());
                    bw.newLine();
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de l’écriture.");
        }
    }
}
