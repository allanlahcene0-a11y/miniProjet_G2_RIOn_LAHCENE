import java.util.ArrayList;
import java.util.List;

public class Avion {

    private String immat;
    private String modele;
    private int capacite;
    private List<Vol> vols;

    public Avion(String immat, String modele, int capacite) {
        this.immat = immat;
        this.modele = modele;
        this.capacite = capacite;
        this.vols = new ArrayList<>();
    }

    public boolean estLibre(String horaire) {
        for (Vol v : vols) {
            if (v.getDateHeure().equals(horaire)) return false;
        }
        return true;
    }

    public void ajouterVol(Vol v) {
        vols.add(v);
    }

    public String getImmat() { return immat; }
    public String getModele() { return modele; }
    public int getCapacite() { return capacite; }
}
