package hr.java.spring.boot.Example.repository;

import hr.java.spring.boot.Example.domain.HardwareType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataTypeRepository extends JpaRepository<HardwareType, Long> {
}
