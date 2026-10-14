import java.util.*;

public class Menu {
    private static final String TXT_FILE     = "data/carriages.txt";
    private static final String VALID_FILE   = "data/valid_carriages.txt";
    private final Scanner scanner = new Scanner(System.in);
    private AbstractStorage listStorage;
    private AbstractStorage mapStorage;

    public void run() {
        listStorage = new ListStorage();
        mapStorage = new MapStorage();

        System.out.println("Загрузка из " + TXT_FILE + "...");
        FileManager.readFromFile(TXT_FILE, listStorage);
        for (Carriage c : listStorage) mapStorage.add(c);

        // Дополнительно сохраняем только валидные в отдельный файл
        FileManager.writeToFile(VALID_FILE, listStorage);
        System.out.println("Загружено валидных: " + listStorage.size()
                + " -> сохранено в " + VALID_FILE);

        while (true) {
            printMenu();
            int choice = readInt("Выбор: ");
            switch (choice) {
                case 1 -> showAll(listStorage, "List");
                case 2 -> showAll(mapStorage, "Map");
                case 3 -> addCarriage();
                case 4 -> editCarriage();
                case 5 -> deleteCarriage();
                case 6 -> sortMenu();
                case 7 -> saveAll();
                case 0 -> { System.out.println("Выход."); return; }
                default -> System.out.println("Нет такого пункта.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n========== МЕНЮ ==========");
        System.out.println("1. Показать List");
        System.out.println("2. Показать Map");
        System.out.println("3. Добавить вагон");
        System.out.println("4. Редактировать вагон");
        System.out.println("5. Удалить вагон");
        System.out.println("6. Сортировка");
        System.out.println("7. Сохранить в файл");
        System.out.println("0. Выход");
        System.out.println("==========================");
    }

    private void showAll(AbstractStorage storage, String label) {
        System.out.println("=== " + label + " (" + storage.size() + " записей) ===");
        for (Carriage c : storage) System.out.println(c);
    }

    private void addCarriage() {
        Carriage c = readCarriageFromConsole(-1);
        if (c == null) return;
        if (listStorage.findById(c.getId()) != null) {
            System.out.println("Вагон с ID " + c.getId() + " уже существует.");
            return;
        }
        listStorage.add(c);
        mapStorage.add(c);
        saveAllFiles();
        System.out.println("Добавлено: " + c);
    }

    private void editCarriage() {
        int id = readInt("ID для редактирования: ");
        if (listStorage.findById(id) == null) {
            System.out.println("Вагон с ID " + id + " не найден.");
            return;
        }
        Carriage c = readCarriageFromConsole(id);
        if (c == null) return;
        listStorage.update(id, c);
        mapStorage.update(id, c);
        saveAllFiles();
        System.out.println("Обновлено: " + c);
    }

    private void deleteCarriage() {
        int id = readInt("ID для удаления: ");
        boolean r1 = listStorage.remove(id);
        boolean r2 = mapStorage.remove(id);
        if (r1 || r2) {
            saveAllFiles();
            System.out.println("Удалено (id=" + id + ")");
        } else {
            System.out.println("Не найдено.");
        }
    }

    private void sortMenu() {
        System.out.println("Сортировать по:");
        System.out.println("1. ID");
        System.out.println("2. Цена");
        System.out.println("3. Вместимость");
        System.out.println("4. Дата выпуска");
        System.out.println("5. Максимальная скорость");
        int ch = readInt("Выбор: ");

        List<Carriage> sorted = listStorage.getAll();
        Comparator<Carriage> cmp = switch (ch) {
            case 1 -> Comparator.comparingInt(Carriage::getId);
            case 2 -> Comparator.comparingDouble(Carriage::getPrice);
            case 3 -> Comparator.comparingInt(Carriage::getCapacity);
            case 4 -> Comparator.comparing(Carriage::getReleaseDate);
            case 5 -> Comparator.comparingInt(Carriage::getMaxSpeed);
            default -> null;
        };
        if (cmp == null) { System.out.println("Нет такого поля."); return; }

        System.out.print("По убыванию? (y/n): ");
        boolean desc = scanner.nextLine().trim().equalsIgnoreCase("y");
        if (desc) cmp = cmp.reversed();

        sorted.sort(cmp);

        System.out.println("=== Отсортировано ===");
        for (Carriage c : sorted) System.out.println(c);
    }

    private void saveAll() {
        saveAllFiles();
        System.out.println("Сохранено в " + TXT_FILE + " и " + VALID_FILE);
    }

    private void saveAllFiles() {
        FileManager.writeToFile(TXT_FILE, listStorage);
        FileManager.writeToFile(VALID_FILE, listStorage);
    }

    private Carriage readCarriageFromConsole(int forcedId) {
        try {
            int typeChoice;
            if (forcedId < 0) {
                System.out.println("Тип: 1-Coupe, 2-Platzkart, 3-SV, 4-Seated");
                typeChoice = readInt("Тип: ");
            } else {
                Carriage old = listStorage.findById(forcedId);
                String t = old.getType().toLowerCase();
                typeChoice = t.equals("coupe") ? 1
                           : t.equals("platzkart") ? 2
                           : t.equals("sv") ? 3 : 4;
                System.out.println("Редактируется тип: " + old.getType());
            }

            int id = forcedId >= 0 ? forcedId : readInt("ID: ");

            System.out.print("Модель: ");
            String model = scanner.nextLine().trim();
            System.out.print("Производитель: ");
            String manufacturer = scanner.nextLine().trim();

            int capacity = readInt("Вместимость: ");
            int maxSpeed = readInt("Макс. скорость: ");
            double weight = readDouble("Вес: ");
            System.out.print("Дата выпуска (yyyy-MM-dd): ");
            Date releaseDate = Carriage.SDF.parse(scanner.nextLine().trim());
            double price = readDouble("Цена: ");

            if (capacity <= 0 || maxSpeed <= 0 || weight <= 0 || price <= 0)
                throw new IllegalArgumentException("числовые значения должны быть > 0");
            if (model.isEmpty() || manufacturer.isEmpty())
                throw new IllegalArgumentException("модель/производитель не должны быть пустыми");

            return switch (typeChoice) {
                case 1 -> {
                    System.out.print("Кондиционер (true/false): ");
                    boolean ac = Boolean.parseBoolean(scanner.nextLine().trim());
                    yield new CoupeCarriage(id, model, manufacturer, capacity, maxSpeed,
                                            weight, releaseDate, price, ac);
                }
                case 2 -> {
                    int side = readInt("Боковых мест: ");
                    yield new PlatzkartCarriage(id, model, manufacturer, capacity, maxSpeed,
                                                weight, releaseDate, price, side);
                }
                case 3 -> {
                    System.out.print("Душ (true/false): ");
                    boolean sh = Boolean.parseBoolean(scanner.nextLine().trim());
                    yield new SVCarriage(id, model, manufacturer, capacity, maxSpeed,
                                         weight, releaseDate, price, sh);
                }
                case 4 -> {
                    System.out.print("USB (true/false): ");
                    boolean usb = Boolean.parseBoolean(scanner.nextLine().trim());
                    yield new SeatedCarriage(id, model, manufacturer, capacity, maxSpeed,
                                             weight, releaseDate, price, usb);
                }
                default -> null;
            };
        } catch (Exception e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
            return null;
        }
    }

    private int readInt(String prompt) {
        while (true) {
            try { System.out.print(prompt); return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Ожидалось целое число."); }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            try { System.out.print(prompt); return Double.parseDouble(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Ожидалось число."); }
        }
    }
}