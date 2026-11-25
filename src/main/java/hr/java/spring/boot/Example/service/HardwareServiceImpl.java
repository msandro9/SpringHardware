package hr.java.spring.boot.Example.service;

import hr.java.spring.boot.Example.domain.Hardware;
import hr.java.spring.boot.Example.dto.HardwareDTO;
import hr.java.spring.boot.Example.repository.HardwareRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class HardwareServiceImpl implements HardwareService {
    private HardwareRepository hardwareRepository;

    @Override
    public List<Hardware> getAllHardware() {
        return hardwareRepository.getAllHardware();
    }

    @Override
    public Hardware getHardwareById(int id) {
        return hardwareRepository.filterHardwareById(id);
    }

    @Override
    public Integer saveNewHardware(HardwareDTO hardwareDTO) {
        return hardwareRepository.saveNewHardware(convertHardwareDtoToHardware(hardwareDTO));
    }

    @Override
    public Optional<HardwareDTO> updateHardware(HardwareDTO hardwareDTO, Integer id) {
        Optional<Hardware> updatedHardwareOptional = hardwareRepository.updateHardware(convertHardwareDtoToHardware(hardwareDTO), id);

        if (updatedHardwareOptional.isPresent()) {
            return Optional.of(convertHardwareToHardwareDto(updatedHardwareOptional.get()));
        }

        return Optional.empty();
    }

    @Override
    public boolean deleteHardwareById(Integer id) {
        return hardwareRepository.deleteArticleById(id);
    }

    @Override
    public boolean hardwareByIdExists(Integer id) {
        return getHardwareById(id) != null;
    }

    private Hardware convertHardwareDtoToHardware(HardwareDTO hardwareDTO) {
        Hardware hardware = new Hardware();
        hardware.setId(hardwareDTO.getId());
        hardware.setName(hardwareDTO.getName());
        hardware.setPrice(hardwareDTO.getPrice());

        return hardware;
    }

    private HardwareDTO convertHardwareToHardwareDto(Hardware hardware) {
        HardwareDTO hardwareDTO = new HardwareDTO();
        hardwareDTO.setId(hardware.getId());
        hardwareDTO.setName(hardware.getName());
        hardwareDTO.setPrice(hardware.getPrice());

        return hardwareDTO;
    }
}
