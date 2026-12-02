package hr.java.spring.boot.Example.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Hardware")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Hardware {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String name;
    long price;

    @ManyToOne
    @JoinColumn(name = "type_id")
    private HardwareType hardwareType;

    public Hardware(String name, Long price) {
        this.name = name;
        this.price = price;
    }

    public Hardware(Long id, String name, long price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}
