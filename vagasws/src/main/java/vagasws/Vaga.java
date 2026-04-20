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
public class Vaga {
    @Id
    @GeneratedValue
    private long id;
    private String titulo;
    private String descricao;
    private String publicacao;
    private boolean ativo;
    private long idEmpresa;
}