package br.mackenzie.webservice.controller;

import br.mackenzie.webservice.model.Empresa;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/empresas")
public class EmpresaController {

    
    private List<Empresa> empresas = new ArrayList<>(List.of(
        new Empresa(1L, "Empresa Alfa LTDA",    "12.345.678/0001-90", "contato@empresa-alfa.com"),
        new Empresa(2L, "Beta Comércio ME",      "98.765.432/0001-10", "beta@comercio.com"),
        new Empresa(3L, "Gamma Serviços S.A.",   "11.222.333/0001-44", "servicos@gamma.com"),
        new Empresa(4L, "Delta Engenharia",      "22.333.444/0001-55", "contato@deltaeng.com"),
        new Empresa(5L, "Epsilon Digital",       "33.444.555/0001-66", "email@epsilondigital.com")
    ));

    private Long proximoId = 6L;

    
    @GetMapping
    public ResponseEntity<List<Empresa>> listarTodas() {
        // HTTP 200 OK + corpo com a lista de empresas convertida para JSON
        return ResponseEntity.ok(empresas);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Empresa> buscarPorId(@PathVariable Long id) {
        Optional<Empresa> empresa = empresas.stream()
            .filter(e -> e.getId().equals(id))
            .findFirst();

        if (empresa.isPresent()) {
            return ResponseEntity.ok(empresa.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    
    @PostMapping
    public ResponseEntity<Empresa> criar(@RequestBody Empresa novaEmpresa) {
        // Gera um ID único para a nova empresa
        novaEmpresa.setId(proximoId++);
        // Adiciona à lista em memória
        empresas.add(novaEmpresa);
        // Retorna 201 Created com o objeto criado (incluindo o ID gerado)
        return ResponseEntity.status(HttpStatus.CREATED).body(novaEmpresa);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Empresa> atualizar(@PathVariable Long id, @RequestBody Empresa dados) {
        for (int i = 0; i < empresas.size(); i++) {
            if (empresas.get(i).getId().equals(id)) {
                // Mantém o ID original e atualiza os demais campos
                dados.setId(id);
                empresas.set(i, dados);
                // 200 OK com o objeto atualizado
                return ResponseEntity.ok(dados);
            }
        }
        return ResponseEntity.notFound().build();
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean removida = empresas.removeIf(e -> e.getId().equals(id));

        if (removida) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
