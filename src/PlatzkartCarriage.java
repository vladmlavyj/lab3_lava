import java.util.Date;

public class PlatzkartCarriage extends Carriage {
    private int sidePlaces;

    public PlatzkartCarriage() { super(); }

    public PlatzkartCarriage(int id, String model, String manufacturer,
                             int capacity, int maxSpeed, double weight,
                             Date releaseDate, double price, int sidePlaces) {
        super(id, "Platzkart", model, manufacturer, capacity, maxSpeed, weight, releaseDate, price);
        this.sidePlaces = sidePlaces;
    }

    public int getSidePlaces() { return sidePlaces; }
    public void setSidePlaces(int sidePlaces) { this.sidePlaces = sidePlaces; }

    @Override public int getComfortLevel() { return 2; }

    @Override public String toString() { return super.toString() + ";" + sidePlaces; }
}