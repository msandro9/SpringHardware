package hr.java.spring.boot.Example.repository;

import hr.java.spring.boot.Example.domain.Hardware;
import hr.java.spring.boot.Example.dto.HardwareDTO;

import java.util.List;
import java.util.Optional;

public interface HardwareRepository {
    List<Hardware> getAllHardware();

    Hardware filterHardwareById(int id);

    public Integer saveNewHardware(Hardware hardware);

    public Optional<Hardware> updateHardware(Hardware hardwareToUpdate, Integer id);

    boolean deleteArticleById(Integer id);
}


