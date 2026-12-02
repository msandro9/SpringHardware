package hr.java.spring.boot.Example.service;

import hr.java.spring.boot.Example.domain.Hardware;
import hr.java.spring.boot.Example.dto.HardwareDTO;
import hr.java.spring.boot.Example.repository.SpringDataHardwareRepository;
import hr.java.spring.boot.Example.repository.SpringDataTypeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class HardwareServiceImpl implements HardwareService {
    private SpringDataHardwareRepository hardwareRepository;
    private SpringDataTypeRepository typeRepository;

    @Override
    public List<Hardware> getAllHardware() {
        return hardwareRepository.findAll();
    }

    @Override
    public Hardware getHardwareById(int id) {
        return hardwareRepository.findById((long) id).orElse(null);
    }

    @Override
    public Integer saveNewHardware(HardwareDTO hardwareDTO) {
        Hardware saved = hardwareRepository.save(convertHardwareDtoToHardware(hardwareDTO));
        return saved.getId().intValue();
    }

    @Override
    public Optional<HardwareDTO> updateHardware(HardwareDTO hardwareDTO, Integer id) {
        return hardwareRepository.findById(id.longValue())
                .map(existing -> {
                    Hardware updated = convertHardwareDtoToHardware(hardwareDTO);
                    updated.setId(existing.getId());
                    return convertHardwareToHardwareDto(hardwareRepository.save(updated));
                });
    }

    @Override
    public boolean deleteHardwareById(Integer id) {
        if (!hardwareRepository.existsById(id.longValue())) {
            return false;
        }
        hardwareRepository.deleteById(id.longValue());
        return true;
    }

    @Override
    public boolean hardwareByIdExists(Integer id) {
        return hardwareRepository.existsById(id.longValue());
    }

    private Hardware convertHardwareDtoToHardware(HardwareDTO dto) {
        Hardware hardware = new Hardware();
        hardware.setId(dto.getId());
        hardware.setName(dto.getName());
        hardware.setPrice(dto.getPrice());
        if (dto.getTypeId() != null) {
            hardware.setHardwareType(typeRepository.findById(dto.getTypeId()).orElse(null));
        }
        return hardware;
    }

    private HardwareDTO convertHardwareToHardwareDto(Hardware hardware) {
        HardwareDTO dto = new HardwareDTO();
        dto.setId(hardware.getId());
        dto.setName(hardware.getName());
        dto.setPrice(hardware.getPrice());
        if (hardware.getHardwareType() != null) {
            dto.setTypeId(hardware.getHardwareType().getId());
        }
        return dto;
    }
}
