package hr.java.spring.boot.Example.controller;

import hr.java.spring.boot.Example.domain.Hardware;
import hr.java.spring.boot.Example.dto.HardwareDTO;
import hr.java.spring.boot.Example.service.HardwareService;
import lombok.AllArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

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
        return ResponseEntity.ok(hardwareService.getHardwareById(id));
    }

    @PostMapping("/new")
    public ResponseEntity<?> saveNewHardware(@Validated @RequestBody HardwareDTO hardwareDTO) {
        hardwareService.saveNewHardware(hardwareDTO);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateHardware(@Validated @RequestBody HardwareDTO hardwareDTO, @PathVariable Integer id) {
        if (hardwareService.hardwareByIdExists(id)) {
            Optional<HardwareDTO> updatedHardware = hardwareService.updateHardware(hardwareDTO, id);
            return ResponseEntity.ok(updatedHardware);
        } else {
            return ResponseEntity.notFound().build();
        }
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
