package vagasws;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Estudante {
    @Id 
    @GeneratedValue
    private long id;
    private String nome;
    private String email;
    private String nascimento;
    private int anoIngresso;
}