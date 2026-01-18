import java.io.*;
import java.util.*;

public class Main {
    private static Map<String, String> dict = new HashMap<>();
    private static String path;


    public static void main(String[] args) {
        String separator = File.separator;
        path = separator + "Users" + separator + "User" + separator + "Desktop" + separator + "dictionary.txt";
        File file = new File(path);

        LoadDictionary(file);
        mainMenu();
    }


    private static void LoadDictionary(File file) {
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(" - ", 2);
                if (parts.length == 2) {
                    dict.put(parts[0].trim(), parts[1].trim());
                }
            }

            System.out.println("Словарь загружен");

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден!" + e.getMessage());
        }
    }

    public static void saveDictionary(){
        try (PrintWriter writer = new PrintWriter(new FileWriter(path))) {
            for (Map.Entry<String, String> entry : dict.entrySet()) {
                writer.println(entry.getKey() + " - " + entry.getValue());
            }
            System.out.println("Словарь сохранен");
        } catch (IOException e) {
            System.out.println("Ошибка сохраненмя: " + e.getMessage());
        }
    }

    private static void removeEntry(){
        Scanner scanner = new Scanner(System.in);

        if (dict.isEmpty()){
            System.out.println("В словаре ничего нет!");
            return;
        }

        System.out.println("\n Словарь");
        printDictionary();

        System.out.println("Введите ключ для удаления: ");
        String key = scanner.nextLine().trim();

        if(dict.containsKey(key)) {
            String removedValue = dict.remove(key);
            System.out.println("Заепись: " + key + " - " + removedValue);

            saveDictionary();
        } else {
            System.out.println("Ключ: " + key + "не найден.");
        }
    }

    private static void findEntry(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите ключ для поиска");
        String key = scanner.nextLine().trim();

        if (dict.containsKey(key)){
            System.out.println("Результат поиска: " + dict.get(key));
        } else{
            System.out.println("Ключ: " + key + "не найден");
        }
    }

    private static void addEntry(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите ключ: ");
        String key = scanner.nextLine().trim();

        if (key.isEmpty()) {
            System.out.println("Ключ не может быть пустым!");
            return;
        }

        if (dict.containsKey(key)) {
            System.out.println("Даннный ключ уже существует! Его значение: " + dict.get(key) + "введите другой ключ.");
            return;
        }

        System.out.println("Введите значение: ");
        String value = scanner.nextLine().trim();

        if (value.isEmpty()) {
            System.out.println("Значение не может быть пустым!");
            return;
        }

        dict.put(key, value);
        System.out.println("Новая запись добавлена:" + key + " - " + value);

        saveDictionary();
    }

    private static void printDictionary(){
        if(dict.isEmpty()){
            System.out.println("Словарь пуст!");
        } else {

            List<String> keys = new ArrayList<>(dict.keySet());
            Collections.sort(keys);

            int count = 1;
            for (String key: keys){
                System.out.printf("%2d. %-15s - %s%n", count++, key, dict.get(key));
            }
        }
    }

    private static void mainMenu(){
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n МЕНЮ СЛОВАРЯ");
            System.out.println("1. Показать словарь");
            System.out.println("2. Найти запись по ключу");
            System.out.println("3. Добавить новую запись");
            System.out.println("4. Удалить запись по ключу");
            System.out.println("5. Сохранить словарь");
            System.out.println("6. Выход");

            String choice;
            choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("\n Содержимое словаря");
                    printDictionary();
                    break;

                case "2":
                    System.out.println("\n Поиск");
                    findEntry();
                    break;

                case "3":
                    System.out.println("\n Добавление записи");
                    addEntry();
                    break;

                case "4":
                    System.out.println("\n Удаление записи");
                    removeEntry();
                    break;

                case "5":
                    System.out.println("\n Сохранить словарь");
                    saveDictionary();
                    break;

                case "6":
                    System.out.println("\n Выход");
                    return;

                default:
                    System.out.println("Такой функции нет!");


            }
        }
    }
}


