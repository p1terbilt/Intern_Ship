package service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import java.io.*;
import java.util.*;

@Component
@Scope("prototype")
public class DictionaryService {
    private final Map<String, String> dictionary = new TreeMap<>();
    private final String filePath;
    private final String dictType;
    private final String dictName;
    private final String keyPattern;
    private final int keyLength;

    public DictionaryService(String filePath, String dictType,
                             String dictName, String keyPattern, int keyLength) {
        this.filePath = filePath;
        this.dictType = dictType;
        this.dictName = dictName;
        this.keyPattern = keyPattern;
        this.keyLength = keyLength;
        // Загружаем файл сразу в конструкторе
        loadFromFile();
    }

    public void loadFromFile() {
        File file = new File(filePath);
        if (file.exists()) {
            try (Scanner scanner = new Scanner(file)) {
                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    String[] parts = line.split(" - ", 2);
                    if (parts.length == 2) {
                        dictionary.put(parts[0].trim(), parts[1].trim());
                    }
                }
                System.out.println(dictName + " загружен. Записей: " + dictionary.size());
            } catch (FileNotFoundException e) {
                System.out.println("Файл не найден: " + filePath);
            }
        }
    }

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            for (Map.Entry<String, String> entry : dictionary.entrySet()) {
                writer.println(entry.getKey() + " - " + entry.getValue());
            }
            System.out.println(dictName + " сохранен");
        } catch (IOException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    public boolean isValidKey(String key) {
        return key != null &&
                key.length() == keyLength &&
                key.matches(keyPattern);
    }

    public void addEntry(String key, String value) {
        dictionary.put(key, value);
    }

    public boolean containsKey(String key) {
        return dictionary.containsKey(key);
    }

    public String getValue(String key) {
        return dictionary.get(key);
    }

    public String removeEntry(String key) {
        return dictionary.remove(key);
    }

    public Set<String> keySet() {
        return dictionary.keySet();
    }

    public boolean isEmpty() {
        return dictionary.isEmpty();
    }

    public int size() {
        return dictionary.size();
    }

    public String getDictType() {
        return dictType;
    }

    public String getDictName() {
        return dictName;
    }

    public String getKeyRequirements() {
        if ("language".equals(dictType)) {
            return "Ключ должен содержать 4 латинские буквы";
        } else {
            return "Ключ должен содержать 5 цифр";
        }
    }
}