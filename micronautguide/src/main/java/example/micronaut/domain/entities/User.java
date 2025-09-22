package example.micronaut.domain.entities;

import io.micronaut.data.annotation.GeneratedValue;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

@MappedEntity("users")
@AllArgsConstructor
@Data
public class User {

    @Id
    @GeneratedValue
    private Long id;

    private String username;
    private String email;

}