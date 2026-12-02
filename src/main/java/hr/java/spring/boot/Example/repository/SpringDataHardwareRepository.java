package hr.java.spring.boot.Example.repository;

import hr.java.spring.boot.Example.domain.Hardware;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataHardwareRepository extends JpaRepository<Hardware, Long> {
}
