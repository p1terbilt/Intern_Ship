package app.repository;

import app.entity.DictKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface DictRepository extends JpaRepository<DictKey, Long> {
    Optional<DictKey> findByDictTypeAndKeyValue(String dictType, String keyValue);

    @Query("SELECT DISTINCT k FROM DictKey k LEFT JOIN k.values v WHERE " +
            "(:type = 'ALL' OR k.dictType = :type) AND " +
            "(LOWER(k.keyValue) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(v.val) LIKE LOWER(CONCAT('%', :query, '%')))")
    List<DictKey> searchByDictAndQuery(@Param("type") String type, @Param("query") String query);
}
