package com.cloudguard.repo;
import com.cloudguard.model.MetricSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MetricRepository extends JpaRepository<MetricSnapshot,Long> {
 List<MetricSnapshot> findTop20ByOrderByCapturedAtDesc();
}
