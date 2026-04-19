public class Pilote extends Employe {

    private String licence;
    private int heuresVol;

    public Pilote(String codeId, String nom, String prenom, String adresse, String contact,
                  String codeEmp, String dateDebut, String licence, int heuresVol) {

        super(codeId, nom, prenom, adresse, contact, codeEmp, dateDebut);
        this.licence = licence;
        this.heuresVol = heuresVol;
    }

    @Override
    public String obtenirInfos() {
        return super.obtenirInfos() + ", Licence: " + licence + ", Heures: " + heuresVol;
    }

    @Override
    public String obtenirRole() {
        return "Pilote";
    }
}
