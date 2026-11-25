package hr.java.spring.boot.Example.repository;

import hr.java.spring.boot.Example.domain.Hardware;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class MockHardwareRepositoryImpl implements HardwareRepository {
    private static List<Hardware> hardwareList;

    static {
        hardwareList = new ArrayList<>();
        hardwareList.add(new Hardware(1L, "GPU", 1000));
        hardwareList.add(new Hardware(2L, "CPU", 800));
        hardwareList.add(new Hardware(3L, "RAM", 600));
    }

    @Override
    public List<Hardware> getAllHardware() {
        return hardwareList;
    }

    @Override
    public Hardware filterHardwareById(int id) {
        for (Hardware h : hardwareList) {
            if (h.getId() == id) {
                return h;
            }
        }

        return null;
    }

    @Override
    public Integer saveNewHardware(Hardware hardware) {
        Integer generatedId = hardwareList.size() + 1;
        hardware.setId(generatedId.longValue());
        hardwareList.add(hardware);
        return generatedId;
    }

    @Override
    public Optional<Hardware> updateHardware(Hardware hardwareToUpdate, Integer id) {
        Optional<Hardware> storedHardwareOptional = hardwareList.stream()
                .filter(a -> Objects.equals(a.getId(), id.longValue()))
                .findFirst();

        if (storedHardwareOptional.isPresent()) {
            Hardware storedHardware = storedHardwareOptional.get();

            storedHardware.setName(hardwareToUpdate.getName());
            storedHardware.setPrice(hardwareToUpdate.getPrice());

            return Optional.of(storedHardware);
        }

        return Optional.empty();
    }

    @Override
    public boolean deleteArticleById(Integer id) {
        return hardwareList.removeIf(hardware -> Objects.equals(hardware.getId(), id.longValue()));
    }
}
