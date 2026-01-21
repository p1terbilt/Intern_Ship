import java.io.*;
import java.util.*;

public class Main {
    private static Map<String, String> languageDict = new HashMap<>();
    private static Map<String, String> numDict = new HashMap<>();

    private static String languagePath;
    private static String numPath;

    private static Map<String, String> currentDict;
    private static String currentDictPath;
    private static String currentDictType;

    public static void main(String[] args) {
        String separator = File.separator;
        String desktopPath = System.getProperty("user.home") + separator + "Desktop" + separator;

        languagePath = desktopPath + "dictionary.txt";
        numPath = desktopPath + "num.txt";

        loadDictionary();
        loadNum();

        mainMenu();
    }

    private static void loadDictionary() {
        File file = new File(languagePath);
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(" - ", 2);
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String value = parts[1].trim();
                    languageDict.put(key, value);
                }
            }
            System.out.println("Словарь из букв загружен.");
        } catch (FileNotFoundException e) {
            System.out.println("Файл dictionary.txt не найден");
        }
    }

    public static void loadNum() {
        File file = new File(numPath);
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(" - ", 2);
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String value = parts[1].trim();
                    numDict.put(key, value);
                }
            }
            System.out.println("Словарь из цифр загружен. Записей: " + numDict.size());
        } catch (FileNotFoundException e) {
            System.out.println("Файл num.txt не найден! Будет создан новый при сохранении.");
        }
    }

    private static boolean isValidLanguageDictKey(String key) {
        if (key == null || key.length() != 4) {
            return false;
        }
        return key.matches("[A-Za-z]{4}");
    }

    private static boolean isValidNumDictKey(String key) {
        if (key == null || key.length() != 5) {
            return false;
        }
        return key.matches("[0-9]{5}");
    }

    public static void saveCurrentDictionary() {
        if (currentDict == null || currentDictPath == null) {
            System.out.println("Нужно выбрать словарь!");
            return;
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(currentDictPath))) {
            for (Map.Entry<String, String> entry : currentDict.entrySet()) {
                writer.println(entry.getKey() + " - " + entry.getValue());
            }
            System.out.println("Словарь сохранен в файл: " + currentDictPath);
        } catch (IOException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    private static void removeEntry() {
        if (currentDict == null) {
            System.out.println("Нужно выбрать словарь!");
            return;
        }

        Scanner scanner = new Scanner(System.in);

        if (currentDict.isEmpty()) {
            System.out.println("В словаре ничего нет!");
            return;
        }

        System.out.println("\nТекущий словарь:");
        printCurrentDictionary();

        System.out.println("Введите ключ для удаления: ");
        String key = scanner.nextLine().trim();

        if (currentDict.containsKey(key)) {
            String removedValue = currentDict.remove(key);
            System.out.println("Запись удалена: " + key + " - " + removedValue);
            saveCurrentDictionary();
        } else {
            System.out.println("Ключ '" + key + "' не найден.");
        }
    }

    private static void findEntry() {
        if (currentDict == null) {
            System.out.println("Нужно выбрать словарь!");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите ключ для поиска: ");
        String key = scanner.nextLine().trim();

        if (currentDict.containsKey(key)) {
            System.out.println("Результат поиска: " + key + " - " + currentDict.get(key));
        } else {
            System.out.println("Ключ '" + key + "' не найден.");
        }
    }

    private static void addEntry() {
        if (currentDict == null) {
            System.out.println("Нужно выбрать словарь!");
            return;
        }

        Scanner scanner = new Scanner(System.in);


        if ("language".equals(currentDictType)) {
            System.out.println("Ключ должен содержать 4 латинские буквы");
        } else {
            System.out.println("Ключ должен содержать 5 цифр");
        }

        System.out.println("Введите ключ: ");
        String key = scanner.nextLine().trim();

        boolean isValidKey = false;
        if ("language".equals(currentDictType)) {
            isValidKey = isValidLanguageDictKey(key);
            if (!isValidKey) {
                System.out.println("Ключ должен содержать 4 латинские буквы!");
                return;
            }
        } else if ("num".equals(currentDictType)) {
            isValidKey = isValidNumDictKey(key);
            if (!isValidKey) {
                System.out.println("Ключ должен содержать 5 цифр!");
                return;
            }
        }

        if (key.isEmpty()) {
            System.out.println("Ключ не может быть пустым!");
            return;
        }

        if (currentDict.containsKey(key)) {
            System.out.println("Данный ключ уже существует!");
            return;
        }

        System.out.println("Введите значение: ");
        String value = scanner.nextLine().trim();

        if (value.isEmpty()) {
            System.out.println("Значение не может быть пустым!");
            return;
        }

        currentDict.put(key, value);
        System.out.println("Новая запись добавлена: " + key + " - " + value);

        saveCurrentDictionary();
    }

    private static void printCurrentDictionary() {
        if (currentDict == null) {
            System.out.println("Нужно выбрать словарь!");
            return;
        }

        if (currentDict.isEmpty()) {
            System.out.println("Словарь пуст!");
        } else {
            System.out.println("Тип: " + getCurrentDictName());
            System.out.println("Количество записей: " + currentDict.size());

            List<String> keys = new ArrayList<>(currentDict.keySet());
            Collections.sort(keys);

            int count = 1;
            for (String key : keys) {
                System.out.printf("%2d. %-15s - %s%n", count++, key, currentDict.get(key));
            }
        }
    }

    private static void selectDictionary() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nВыбор словаря:");
        System.out.println("1. Словарь букв (4 латинские буквы)");
        System.out.println("2. Словарь цифр (5 цифр)");
        System.out.print("Выберите словарь: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                currentDict = languageDict;
                currentDictPath = languagePath;
                currentDictType = "language";
                System.out.println("Выбран словарь букв");
                break;
            case "2":
                currentDict = numDict;
                currentDictPath = numPath;
                currentDictType = "num";
                System.out.println("Выбран словарь цифр");
                break;
            default:
                System.out.println("Неверный выбор!");
        }
    }

    private static String getCurrentDictName() {
        if ("language".equals(currentDictType)) {
            return "словарь букв";
        } else if ("num".equals(currentDictType)) {
            return "словарь цифр";
        }
        return "неизвестный словарь";
    }

    private static void mainMenu() {
        Scanner scanner = new Scanner(System.in);

        // Автоматически выбираем первый словарь при запуске
        if (currentDict == null) {
            currentDict = languageDict;
            currentDictPath = languagePath;
            currentDictType = "language";
        }

        while (true) {
            System.out.println("\n Главное менб");
            System.out.println("Текущий словарь: " + getCurrentDictName());
            System.out.println("1. Выбрать словарь");
            System.out.println("2. Показать текущий словарь");
            System.out.println("3. Найти запись по ключу");
            System.out.println("4. Добавить новую запись");
            System.out.println("5. Удалить запись по ключу");
            System.out.println("6. Сохранить словарь");
            System.out.println("7. Выход");

            System.out.print("Выберите действие: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    selectDictionary();
                    break;
                case "2":
                    System.out.println("\nСодержимое словаря:");
                    printCurrentDictionary();
                    break;
                case "3":
                    findEntry();
                    break;
                case "4":
                    addEntry();
                    break;
                case "5":
                    removeEntry();
                    break;
                case "6":
                    saveCurrentDictionary();
                    break;
                case "7":
                    System.out.println("Выход из программы.");
                    return;
                default:
                    System.out.println("Выберите доступную функцию");
            }
        }
    }
}