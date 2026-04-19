import java.util.ArrayList;
import java.util.List;

public class PersonnelCabine extends Employe {

    private String qualification;
    private List<Vol> volsAffectes;

    public PersonnelCabine(String codeId, String nom, String prenom, String adresse, String contact,
                           String codeEmp, String dateDebut, String qualification) {

        super(codeId, nom, prenom, adresse, contact, codeEmp, dateDebut);
        this.qualification = qualification;
        this.volsAffectes = new ArrayList<>();
    }

    @Override
    public String obtenirInfos() {
        return super.obtenirInfos() + ", Qualification: " + qualification;
    }

    @Override
    public String obtenirRole() {
        return "Personnel Cabine";
    }

    public void affecterVol(Vol v) {
        if (!volsAffectes.contains(v)) volsAffectes.add(v);
    }

    public List<Vol> getVolsAffectes() {
        return new ArrayList<>(volsAffectes);
    }
}

