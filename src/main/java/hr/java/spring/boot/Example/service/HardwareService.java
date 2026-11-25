package hr.java.spring.boot.Example.service;

import hr.java.spring.boot.Example.domain.Hardware;
import hr.java.spring.boot.Example.dto.HardwareDTO;

import java.util.List;
import java.util.Optional;

public interface HardwareService {
    List<Hardware> getAllHardware();

    Hardware getHardwareById(int id);

    Integer saveNewHardware(HardwareDTO hardwareDTO);

    Optional<HardwareDTO> updateHardware(HardwareDTO hardwareDTO, Integer id);

    boolean deleteHardwareById(Integer id);

    boolean hardwareByIdExists(Integer id);
}
