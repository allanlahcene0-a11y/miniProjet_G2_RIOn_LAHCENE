public class Employe extends Personne implements EmployeI {

    private String codeEmp;
    private String dateDebut;

    public Employe(String codeId, String nom, String prenom, String adresse, String contact,
                   String codeEmp, String dateDebut) {

        super(codeId, nom, prenom, adresse, contact);
        this.codeEmp = codeEmp;
        this.dateDebut = dateDebut;
    }

    @Override
    public String obtenirInfos() {
        return super.obtenirInfos() + ", Numéro Employé: " + codeEmp + ", Début: " + dateDebut;
    }

    @Override
    public String obtenirRole() {
        return "Employé";
    }

    public String getCodeEmp() { return codeEmp; }
    public String getDateDebut() { return dateDebut; }
}
