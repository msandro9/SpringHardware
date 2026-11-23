package hr.java.spring.boot.Example.controller;

import hr.java.spring.boot.Example.domain.Hardware;
import hr.java.spring.boot.Example.service.HardwareService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/hardware")
@AllArgsConstructor
public class HardwareController {
    private HardwareService hardwareService;

    @GetMapping
    public List<Hardware> getHardware() {
        return hardwareService.getAllHardware();
    }
}
