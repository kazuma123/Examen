package exam.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
public class PetResponse {

    private String transcationId;
    private String name;
    private String status;
    private LocalDateTime dateCreated;
}
