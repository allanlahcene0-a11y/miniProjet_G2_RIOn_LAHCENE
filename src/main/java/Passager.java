import java.util.ArrayList;
import java.util.List;

public class Passager extends Personne {

    private String passeport;
    private List<Reservation> reservations;

    public Passager(String codeId, String nom, String prenom, String adresse, String contact, String passeport) {
        super(codeId, nom, prenom, adresse, contact);
        this.passeport = passeport;
        this.reservations = new ArrayList<>();
    }

    public Reservation reserverVol(Vol v, String codeRes) {
        Reservation r = new Reservation(codeRes, v.getCodeVol());
        reservations.add(r);
        v.ajouterReservation(r);
        return r;
    }

    public void annulerReservation(String codeRes) {
        for (Reservation r : reservations) {
            if (r.getCodeReservation().equals(codeRes)) r.annulerReservation();
        }
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
}
