import java.io.*;
import java.util.Date;

public class FileManager {
    private static final String LOG_FILE     = "data/errors.log";
    private static final String VALID_FILE   = "data/valid_carriages.txt";
    private static final String INVALID_FILE = "data/invalid_carriages.txt";

    public static void readFromFile(String filename, AbstractStorage storage) {
        int rejected = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(filename));
             PrintWriter log        = new PrintWriter(new FileWriter(LOG_FILE, true));
             PrintWriter invalidOut = new PrintWriter(new FileWriter(INVALID_FILE))) {

            invalidOut.println("id;type;model;manufacturer;capacity;maxSpeed;weight;releaseDate;price;extra");

            String line = reader.readLine();   // заголовок
            int lineNumber = 1;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) continue;
                try {
                    Carriage c = parseCarriage(line);
                    storage.add(c);
                } catch (Exception e) {
                    rejected++;
                    invalidOut.println(line);
                    String msg = "Строка " + lineNumber + ": " + e.getMessage() + " | " + line;
                    System.out.println("[ОШИБКА] " + msg);
                    log.println(new Date() + " - " + msg);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }

        // Все прошедшие проверку — в отдельный файл
        writeToFile(VALID_FILE, storage);

        System.out.println("Валидных: " + storage.size()
                + ", отклонено: " + rejected
                + " (см. " + INVALID_FILE + " и " + LOG_FILE + ")");
    }

    private static Carriage parseCarriage(String line) throws Exception {
        String[] p = line.split(";", -1);
        if (p.length < 9) throw new IllegalArgumentException("мало полей: " + p.length);

        int id = Integer.parseInt(p[0].trim());
        String type = p[1].trim();
        String model = p[2].trim();
        String manufacturer = p[3].trim();
        int capacity = Integer.parseInt(p[4].trim());
        int maxSpeed = Integer.parseInt(p[5].trim());
        double weight = Double.parseDouble(p[6].trim());
        Date releaseDate = Carriage.SDF.parse(p[7].trim());
        double price = Double.parseDouble(p[8].trim());
        String extra = p.length > 9 ? p[9].trim() : "";

        if (id <= 0)
            throw new IllegalArgumentException("ID должен быть > 0");
        if (capacity <= 0 || maxSpeed <= 0 || weight <= 0 || price <= 0)
            throw new IllegalArgumentException("числовые значения должны быть > 0");
        if (model.isEmpty() || manufacturer.isEmpty())
            throw new IllegalArgumentException("пустые обязательные поля");

        return switch (type.toLowerCase()) {
            case "coupe"     -> new CoupeCarriage(id, model, manufacturer, capacity, maxSpeed,
                                                  weight, releaseDate, price,
                                                  "true".equalsIgnoreCase(extra));
            case "platzkart" -> new PlatzkartCarriage(id, model, manufacturer, capacity, maxSpeed,
                                                  weight, releaseDate, price,
                                                  extra.isEmpty() ? 0 : Integer.parseInt(extra));
            case "sv"        -> new SVCarriage(id, model, manufacturer, capacity, maxSpeed,
                                                  weight, releaseDate, price,
                                                  "true".equalsIgnoreCase(extra));
            case "seated"    -> new SeatedCarriage(id, model, manufacturer, capacity, maxSpeed,
                                                  weight, releaseDate, price,
                                                  "true".equalsIgnoreCase(extra));
            default -> throw new IllegalArgumentException("неизвестный тип: " + type);
        };
    }

    public static void writeToFile(String filename, AbstractStorage storage) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("id;type;model;manufacturer;capacity;maxSpeed;weight;releaseDate;price;extra");
            for (Carriage c : storage) {
                writer.println(c.toString());
            }
        } catch (IOException e) {
            System.out.println("Ошибка записи файла: " + e.getMessage());
        }
    }
}