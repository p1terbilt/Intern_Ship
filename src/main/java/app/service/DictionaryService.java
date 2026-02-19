package app.service;

import app.entity.DictKey;
import app.entity.DictValue;
import app.repository.DictRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class DictionaryService {
    private final DictRepository repository;

    public DictionaryService(DictRepository repository) {
        this.repository = repository;
    }

    public List<DictKey> search(String type, String query) {
        if (query == null) query = "";
        return repository.searchByDictAndQuery(type, query);
    }

    public DictKey getKeyById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Transactional
    public void saveOrUpdate(Long id, String dictType, String keyStr, String newVal) {
        validate(dictType, keyStr);

        DictKey dictKey = repository.findById(id != null ? id : -1L)
                .orElseGet(() -> repository.findByDictTypeAndKeyValue(dictType, keyStr)
                        .orElse(new DictKey(dictType, keyStr)));

        if (newVal != null && !newVal.isBlank()) {
            boolean exists = dictKey.getValues().stream().anyMatch(v -> v.getVal().equals(newVal.trim()));
            if (!exists) {
                dictKey.addValue(new DictValue(newVal.trim()));
            }
        }
        repository.save(dictKey);
    }

    @Transactional
    public void deleteKey(Long keyId) {
        repository.deleteById(keyId);
    }

    @Transactional
    public void deleteValue(Long keyId, Long valueId) {
        DictKey key = repository.findById(keyId).orElseThrow();
        key.getValues().removeIf(v -> v.getId().equals(valueId));
        repository.save(key);
    }

    private void validate(String dictType, String key) {
        if ("LANGUAGE".equals(dictType) && !key.matches("[A-Za-z]{4}")) {
            throw new IllegalArgumentException("Ключ словаря букв должен содержать ровно 4 латинские буквы.");
        }
        if ("NUM".equals(dictType) && !key.matches("[0-9]{5}")) {
            throw new IllegalArgumentException("Ключ словаря цифр должен содержать ровно 5 цифр.");
        }
    }
}
