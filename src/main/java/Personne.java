public abstract class Personne {

    private String codeId;
    private String nomPers;
    private String prenomPers;
    private String adressePers;
    private String infoContact;

    public Personne(String codeId, String nomPers, String prenomPers, String adressePers, String infoContact) {
        this.codeId = codeId;
        this.nomPers = nomPers;
        this.prenomPers = prenomPers;
        this.adressePers = adressePers;
        this.infoContact = infoContact;
    }

    public String obtenirInfos() {
        return "ID: " + codeId + ", Nom: " + nomPers + ", Prénom: " + prenomPers +
                ", Adresse: " + adressePers + ", Contact: " + infoContact;
    }

    public String getCodeId() { return codeId; }
    public void setCodeId(String c) { this.codeId = c; }

    public String getNomPers() { return nomPers; }
    public void setNomPers(String n) { this.nomPers = n; }

    public String getPrenomPers() { return prenomPers; }
    public void setPrenomPers(String p) { this.prenomPers = p; }

    public String getAdressePers() { return adressePers; }
    public void setAdressePers(String a) { this.adressePers = a; }

    public String getInfoContact() { return infoContact; }
    public void setInfoContact(String c) { this.infoContact = c; }
}
