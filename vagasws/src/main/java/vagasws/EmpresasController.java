package vagasws;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@RestController

public class EmpresasController {
    private List<Empresas> empresass = new ArrayList<>();
    public EmpresasController(){
        empresass.add(new Empresas(1, "Empresa Alfa LTDA", "12.345.678/0001-90", "contato@empresa-alfa.com"));
        empresass.add(new Empresas(2, "Beta Comércio ME", "98.765.432/0001-10", "beta@comercio.com"));

    }

    
    @GetMapping("/fci/api/empresass")
    public Iterable<Empresas> getEmpresas(){
        return empresass;
    }

    @GetMapping("/fci/api/empresass/{id}")
    public Empresas getEmpresass(@PathVariable long id){
        Empresas resposta = null;
        for (Empresas e: empresass){
            if (e.getId() == id){
                resposta = e;
                break;
            }
        }
        return resposta;
    }

    @PostMapping("/fci/api/empresass")
    public Empresas creatEmpresas(@RequestBody Empresas novaEmpresas){
        long maiorId = 1;
        for (Empresas e: empresass){
            if (e.getId() > maiorId){
                maiorId = e.getId();
            }
        }
        long novoId = maiorId + 1;
        novaEmpresas.setId(novoId);
        empresass.add(novaEmpresas);
        return novaEmpresas;
    }
}
