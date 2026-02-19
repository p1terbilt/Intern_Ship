package app.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "dict_values", indexes = {
        @Index(name = "idx_val", columnList = "val")
})
public class DictValue {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "val", nullable = false)
    private String val;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "key_id", nullable = false)
    @JsonIgnore
    private DictKey dictKey;

    public DictValue() {}
    public DictValue(String val) { this.val = val; }

    public Long getId() { return id; }
    public String getVal() { return val; }
    public void setVal(String val) { this.val = val; }
    public DictKey getDictKey() { return dictKey; }
    public void setDictKey(DictKey dictKey) { this.dictKey = dictKey; }
}

