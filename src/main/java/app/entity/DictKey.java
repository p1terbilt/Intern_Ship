package app.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "dict_keys", indexes = {
        @Index(name = "idx_dict_type", columnList = "dict_type"),
        @Index(name = "idx_key_value", columnList = "key_value")
})
public class DictKey {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "dict_type", nullable = false)
    private String dictType;

    @Column(name = "key_value", nullable = false)
    private String keyValue;

    @OneToMany(mappedBy = "dictKey", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DictValue> values = new ArrayList<>();

    public DictKey() {}
    public DictKey(String dictType, String keyValue) { this.dictType = dictType; this.keyValue = keyValue; }

    public Long getId() { return id; }
    public String getDictType() { return dictType; }
    public void setDictType(String dictType) { this.dictType = dictType; }
    public String getKeyValue() { return keyValue; }
    public void setKeyValue(String keyValue) { this.keyValue = keyValue; }
    public List<DictValue> getValues() { return values; }
    public void addValue(DictValue value) { values.add(value); value.setDictKey(this); }
}
