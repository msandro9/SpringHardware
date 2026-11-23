package hr.java.spring.boot.Example.repository;

import hr.java.spring.boot.Example.domain.Hardware;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@AllArgsConstructor
public class MockHardwareRepositoryImpl implements HardwareRepository {
    private static List<Hardware> hardware;

    static {
        hardware = new ArrayList<>();
        hardware.add(new Hardware(1, "GPU", 1000));
        hardware.add(new Hardware(2, "CPU", 800));
        hardware.add(new Hardware(3, "RAM", 600));
    }

    @Override
    public List<Hardware> getAllHardware() {
        return hardware;
    }

    @Override
    public Hardware filterHardwareById(int id) {
        for (Hardware h : hardware) {
            if (h.getId() == id) {
                return h;
            }
        }

        return null;
    }
}
