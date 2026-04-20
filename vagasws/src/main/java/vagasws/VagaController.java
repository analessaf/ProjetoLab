package vagasws;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VagaController {
    private List<Vaga> vagas = new ArrayList<>();

    public VagaController() {
        vagas.add(new Vaga(1, "Desenvolvedor Java", "Atuação em projetos backend com Java e Spring. Experiência desejada em APIs REST.", "2025-10-01", true, 1));
        vagas.add(new Vaga(2, "Analista de Suporte Técnico", "Suporte a clientes, resolução de chamados e participação em treinamentos internos.", "2025-09-27", true, 2));
        vagas.add(new Vaga(3, "Engenheiro de Software", "Desenvolvimento de soluções para sistemas corporativos, integração e automação.", "2025-10-03", false, 3));
        vagas.add(new Vaga(4, "Analista de Dados", "Manipulação e análise de grandes volumes de dados. Conhecimentos de SQL e Python.", "2025-09-18", true, 4));
        vagas.add(new Vaga(5, "Designer Digital", "Criação de materiais gráficos, UX/UI e participação em campanhas de marketing.", "2025-09-30", false, 5));
        vagas.add(new Vaga(6, "Consultor de Projetos", "Elaboração e acompanhamento de projetos empresariais e treinamentos.", "2025-10-06", true, 1));
        vagas.add(new Vaga(7, "Programador Full Stack", "Desenvolvimento de aplicações web frontend e backend com foco em automação.", "2025-10-04", true, 2));
    }

    @Autowired
    private VagaRepository vagaRepo;

    @GetMapping("/fci/api/vagas")
    public Iterable<Vaga> getVagas() {
        return vagaRepo.findAll();
    }

    @GetMapping("/fci/api/vagas/{id}")
    public Vaga getVaga(@PathVariable long id) {
        Optional<Vaga> vaga = vagaRepo.findById(id);
        return vaga.orElse(null);
    }

    @PostMapping("/fci/api/vagas")
    public Vaga createVaga(@RequestBody Vaga nova) {
        return vagaRepo.save(nova);
    }

    @PutMapping("/fci/api/vagas/{id}")
    public Vaga updateVaga(@PathVariable long id, @RequestBody Vaga atualizada) {
        Optional<Vaga> vagaOpt = vagaRepo.findById(id);
        if (vagaOpt.isEmpty()) return null;
        Vaga vaga = vagaOpt.get();
        vaga.setTitulo(atualizada.getTitulo());
        vaga.setDescricao(atualizada.getDescricao());
        vaga.setPublicacao(atualizada.getPublicacao());
        vaga.setAtivo(atualizada.isAtivo());
        vaga.setIdEmpresa(atualizada.getIdEmpresa());

        return vagaRepo.save(vaga);
    }

    @DeleteMapping("/fci/api/vagas/{id}")
    public void deleteVaga(@PathVariable long id) {
        vagaRepo.deleteById(id);
    }
}