package hr.java.spring.boot.Example.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Hardware {
    Long id;
    String name;
    long price;

    public Hardware(String name, Long price) {
        this.name = name;
        this.price = price;
    }
}
