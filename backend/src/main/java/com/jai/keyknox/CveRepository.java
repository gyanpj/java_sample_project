package com.jai.keyknox;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface CveRepository extends JpaRepository<Cve, Long> {
    Optional<Cve> findByCveId(String cveId);
}
