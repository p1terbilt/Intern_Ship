import config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import service.DictionaryService;
import java.util.*;

public class Main {
    private static DictionaryService currentDict;
    private static DictionaryService languageDict;
    private static DictionaryService numDict;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            languageDict = context.getBean("languageDictionary", DictionaryService.class);
            numDict = context.getBean("numDictionary", DictionaryService.class);
            currentDict = languageDict;

            mainMenu();
        }
    }

    private static void mainMenu() {
        while (true) {
            System.out.println("\n========== ГЛАВНОЕ МЕНЮ ==========");
            System.out.println("Текущий словарь: " + currentDict.getDictName());
            System.out.println("Записей: " + currentDict.size());
            System.out.println("==================================");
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
                case "1": selectDictionary(); break;
                case "2": printCurrentDictionary(); break;
                case "3": findEntry(); break;
                case "4": addEntry(); break;
                case "5": removeEntry(); break;
                case "6":
                    currentDict.saveToFile();
                    System.out.println("Словарь сохранен");
                    break;
                case "7":
                    System.out.println("Выход из программы.");
                    return;
                default:
                    System.out.println("Выберите доступную функцию");
            }
        }
    }

    private static void selectDictionary() {
        System.out.println("\nВыбор словаря:");
        System.out.println("1. " + languageDict.getDictName());
        System.out.println("2. " + numDict.getDictName());
        System.out.print("Выберите словарь: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                currentDict = languageDict;
                System.out.println("Выбран " + currentDict.getDictName());
                break;
            case "2":
                currentDict = numDict;
                System.out.println("Выбран " + currentDict.getDictName());
                break;
            default:
                System.out.println("Неверный выбор!");
        }
    }

    private static void printCurrentDictionary() {
        System.out.println("\n" + currentDict.getDictName() + ":");

        if (currentDict.isEmpty()) {
            System.out.println("Словарь пуст!");
            return;
        }

        System.out.println("Количество записей: " + currentDict.size());
        System.out.println("----------------------------------------");

        List<String> keys = new ArrayList<>(currentDict.keySet());
        Collections.sort(keys);

        int count = 1;
        for (String key : keys) {
            System.out.printf("%2d. %-15s - %s%n",
                    count++, key, currentDict.getValue(key));
        }
    }

    private static void findEntry() {
        System.out.print("Введите ключ для поиска: ");
        String key = scanner.nextLine().trim();

        if (currentDict.containsKey(key)) {
            System.out.println("Результат поиска: " + key + " - " + currentDict.getValue(key));
        } else {
            System.out.println("Ключ '" + key + "' не найден.");
        }
    }

    private static void addEntry() {
        System.out.println("\n" + currentDict.getKeyRequirements());
        System.out.print("Введите ключ: ");
        String key = scanner.nextLine().trim();

        if (!currentDict.isValidKey(key)) {
            System.out.println(currentDict.getKeyRequirements() + "!");
            return;
        }

        if (currentDict.containsKey(key)) {
            System.out.println("Данный ключ уже существует!");
            return;
        }

        System.out.print("Введите значение: ");
        String value = scanner.nextLine().trim();

        if (value.isEmpty()) {
            System.out.println("Значение не может быть пустым!");
            return;
        }

        currentDict.addEntry(key, value);
        System.out.println("Новая запись добавлена: " + key + " - " + value);
        currentDict.saveToFile();
    }

    private static void removeEntry() {
        if (currentDict.isEmpty()) {
            System.out.println("В словаре ничего нет!");
            return;
        }

        System.out.println("\nТекущий словарь:");
        printCurrentDictionary();

        System.out.print("Введите ключ для удаления: ");
        String key = scanner.nextLine().trim();

        if (currentDict.containsKey(key)) {
            String removedValue = currentDict.removeEntry(key);
            System.out.println("Запись удалена: " + key + " - " + removedValue);
            currentDict.saveToFile();
        } else {
            System.out.println("Ключ '" + key + "' не найден.");
        }
    }
}