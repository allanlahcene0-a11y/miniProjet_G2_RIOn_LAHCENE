import java.util.ArrayList;
import java.util.List;

public class Aeroport {

    private String nom;
    private String ville;
    private String description;
    private List<Vol> vols;

    public Aeroport(String nom, String ville, String description) {
        this.nom = nom;
        this.ville = ville;
        this.description = description;
        this.vols = new ArrayList<>();
    }

    public void ajouterVol(Vol v) {
        vols.add(v);
    }
}
