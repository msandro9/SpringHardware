package hr.java.spring.boot.Example.repository;

import hr.java.spring.boot.Example.domain.Hardware;

import java.util.List;

public interface HardwareRepository {
    List<Hardware> getAllHardware();

    Hardware filterHardwareById(int id);
}

