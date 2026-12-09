package hr.java.spring.boot.Example.controller;

import hr.java.spring.boot.Example.domain.Hardware;
import hr.java.spring.boot.Example.dto.HardwareDTO;
import hr.java.spring.boot.Example.service.HardwareService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/hardware")
@AllArgsConstructor
public class HardwareController {
    private HardwareService hardwareService;

    @GetMapping
    public ResponseEntity<List<Hardware>> getHardware() {
        return ResponseEntity.ok(hardwareService.getAllHardware().stream().toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Hardware> getHardwareById(@PathVariable int id) {
        Hardware hardware = hardwareService.getHardwareById(id);
        if (hardware == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Hardware with id " + id + " not found");
        }
        return ResponseEntity.ok(hardware);
    }

    @PostMapping("/new")
    public ResponseEntity<HardwareDTO> saveNewHardware(@Validated @RequestBody HardwareDTO hardwareDTO) {
        if (hardwareDTO.getId() != null && hardwareService.hardwareByIdExists(hardwareDTO.getId().intValue())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Hardware with id " + hardwareDTO.getId() + " already exists");
        }
        Integer newId = hardwareService.saveNewHardware(hardwareDTO);
        hardwareDTO.setId(newId.longValue());
        return ResponseEntity.status(HttpStatus.CREATED).body(hardwareDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HardwareDTO> updateHardware(@Validated @RequestBody HardwareDTO hardwareDTO, @PathVariable Integer id) {
        if (!hardwareService.hardwareByIdExists(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Hardware with id " + id + " not found");
        }
        HardwareDTO updated = hardwareService.updateHardware(hardwareDTO, id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Hardware with id " + id + " not found"));
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteHardware(@PathVariable Integer id) {
        if (hardwareService.hardwareByIdExists(id)) {
            boolean result = hardwareService.deleteHardwareById(id);

            if (result) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}