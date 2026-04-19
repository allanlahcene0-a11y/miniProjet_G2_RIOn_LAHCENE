public class Reservation {

    private String codeReservation;
    private String codeVol;
    private boolean active;

    public Reservation(String codeReservation, String codeVol) {
        this.codeReservation = codeReservation;
        this.codeVol = codeVol;
        this.active = true;
    }

    public void annulerReservation() {
        active = false;
    }

    public String getCodeReservation() { return codeReservation; }
    public String getCodeVol() { return codeVol; }
    public boolean isActive() { return active; }
}

