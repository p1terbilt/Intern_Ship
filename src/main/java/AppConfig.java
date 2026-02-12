package config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import service.DictionaryService;

@Configuration
@ComponentScan("service")
@PropertySource("classpath:application.properties")
public class AppConfig {

    @Value("${desktop.path:${user.home}/Desktop/}")
    private String desktopPath;

    @Bean
    public String desktopPath() {
        return desktopPath;
    }

    @Bean
    public DictionaryService languageDictionary(
            @Value("${dictionary.language.file:dictionary.txt}") String fileName) {
        return new DictionaryService(
                desktopPath + fileName,
                "language",
                "словарь букв",
                "[A-Za-z]{4}",
                4
        );
    }

    @Bean
    public DictionaryService numDictionary(
            @Value("${dictionary.num.file:num.txt}") String fileName) {
        return new DictionaryService(
                desktopPath + fileName,
                "num",
                "словарь цифр",
                "[0-9]{5}",
                5
        );
    }
}