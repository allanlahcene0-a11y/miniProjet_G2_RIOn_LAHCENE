import java.util.ArrayList;
import java.util.List;

public class Vol {

    private String codeVol;
    private String dateHeure;
    private String destination;
    private List<Reservation> reservations;

    public Vol(String codeVol, String dateHeure, String destination) {
        this.codeVol = codeVol;
        this.dateHeure = dateHeure;
        this.destination = destination;
        this.reservations = new ArrayList<>();
    }

    public void ajouterReservation(Reservation r) {
        reservations.add(r);
    }

    public String getCodeVol() { return codeVol; }
    public String getDateHeure() { return dateHeure; }
    public String getDestination() { return destination; }

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }
}


