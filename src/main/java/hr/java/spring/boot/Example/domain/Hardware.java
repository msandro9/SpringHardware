package hr.java.spring.boot.Example.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Hardware {
    long id;
    String name;
    long price;
}
