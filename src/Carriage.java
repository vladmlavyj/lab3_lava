import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class Carriage {
    private int id;
    private String type;
    private String model;
    private String manufacturer;
    private int capacity;
    private int maxSpeed;
    private double weight;
    private Date releaseDate;
    private double price;

    public static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy-MM-dd");
    static { SDF.setLenient(false); }

    public Carriage() { }

    public Carriage(int id, String type, String model, String manufacturer,
                    int capacity, int maxSpeed, double weight,
                    Date releaseDate, double price) {
        this.id = id;
        this.type = type;
        this.model = model;
        this.manufacturer = manufacturer;
        this.capacity = capacity;
        this.maxSpeed = maxSpeed;
        this.weight = weight;
        this.releaseDate = releaseDate;
        this.price = price;
    }

    public abstract int getComfortLevel();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public int getMaxSpeed() { return maxSpeed; }
    public void setMaxSpeed(int maxSpeed) { this.maxSpeed = maxSpeed; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public Date getReleaseDate() { return releaseDate; }
    public void setReleaseDate(Date releaseDate) { this.releaseDate = releaseDate; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.join(";",
            String.valueOf(id), type, model, manufacturer,
            String.valueOf(capacity), String.valueOf(maxSpeed),
            String.valueOf(weight),
            releaseDate != null ? SDF.format(releaseDate) : "",
            String.valueOf(price));
    }
}