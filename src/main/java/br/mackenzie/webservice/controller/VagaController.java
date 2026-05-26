package br.mackenzie.webservice.controller;

import br.mackenzie.webservice.model.Vaga;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/vagas")
public class VagaController {

    
    private List<Vaga> vagas = new ArrayList<>(List.of(
        new Vaga(1L, "Desenvolvedor Java",
            "Atuação em projetos backend com Java e Spring. Experiência desejada em APIs REST.",
            LocalDate.of(2025, 10, 1), true, 1L),

        new Vaga(2L, "Analista de Suporte Técnico",
            "Suporte a clientes, resolução de chamados e participação em treinamentos internos.",
            LocalDate.of(2025, 9, 27), true, 2L),

        new Vaga(3L, "Engenheiro de Software",
            "Desenvolvimento de soluções para sistemas corporativos, integração e automação.",
            LocalDate.of(2025, 10, 3), false, 3L),

        new Vaga(4L, "Analista de Dados",
            "Manipulação e análise de grandes volumes de dados. Conhecimentos de SQL e Python.",
            LocalDate.of(2025, 9, 18), true, 4L),

        new Vaga(5L, "Designer Digital",
            "Criação de materiais gráficos, UX/UI e participação em campanhas de marketing.",
            LocalDate.of(2025, 9, 30), false, 5L),

        new Vaga(6L, "Consultor de Projetos",
            "Elaboração e acompanhamento de projetos empresariais e treinamentos.",
            LocalDate.of(2025, 10, 6), true, 1L),

        new Vaga(7L, "Programador Full Stack",
            "Desenvolvimento de aplicações web frontend e backend com foco em automação.",
            LocalDate.of(2025, 10, 4), true, 2L)
    ));

    private Long proximoId = 8L;

    
    @GetMapping
    public ResponseEntity<List<Vaga>> listarTodas() {
        return ResponseEntity.ok(vagas);
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<Vaga> buscarPorId(@PathVariable Long id) {
        Optional<Vaga> vaga = vagas.stream()
            .filter(v -> v.getId().equals(id))
            .findFirst();

        return vaga
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    
    @GetMapping("/empresa/{idEmpresa}")
    public ResponseEntity<List<Vaga>> listarPorEmpresa(@PathVariable Long idEmpresa) {
        List<Vaga> vagasDaEmpresa = vagas.stream()
            .filter(v -> v.getIdEmpresa().equals(idEmpresa))
            .toList(); // Coleta os resultados em uma nova lista
        return ResponseEntity.ok(vagasDaEmpresa);
    }

    @PostMapping
    public ResponseEntity<Vaga> criar(@RequestBody Vaga novaVaga) {
        novaVaga.setId(proximoId++);
        vagas.add(novaVaga);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaVaga);
    }

   
    @PutMapping("/{id}")
    public ResponseEntity<Vaga> atualizar(@PathVariable Long id, @RequestBody Vaga dados) {
        for (int i = 0; i < vagas.size(); i++) {
            if (vagas.get(i).getId().equals(id)) {
                dados.setId(id);
                vagas.set(i, dados);
                return ResponseEntity.ok(dados);
            }
        }
        return ResponseEntity.notFound().build();
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean removida = vagas.removeIf(v -> v.getId().equals(id));
        if (removida) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
