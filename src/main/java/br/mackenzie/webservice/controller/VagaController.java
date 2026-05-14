package br.mackenzie.webservice.controller;

import br.mackenzie.webservice.model.Vaga;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/*
 * ============================================================
 *  CONTROLLER: VagaController
 * ============================================================
 *
 * Gerencia o recurso VAGA no Web Service REST.
 * URL base: http://localhost:8080/vagas
 *
 * Endpoints disponíveis:
 *   GET    /vagas               → lista todas as vagas
 *   GET    /vagas/{id}          → busca vaga pelo ID
 *   GET    /vagas/empresa/{id}  → lista vagas de uma empresa específica
 *   POST   /vagas               → cria nova vaga
 *   PUT    /vagas/{id}          → atualiza vaga existente
 *   DELETE /vagas/{id}          → remove vaga
 *
 * Diferencial deste controller:
 *   Possui um endpoint extra GET /vagas/empresa/{idEmpresa} que
 *   filtra as vagas por empresa — útil para ver quais vagas pertencem
 *   a cada empresa.
 * ============================================================
 */
@RestController
@RequestMapping("/vagas")
public class VagaController {

    /*
     * Lista em memória com as 7 vagas do enunciado.
     * O último parâmetro (Long) é o idEmpresa — referência à empresa dona da vaga.
     */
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

    // Próximo ID para novas vagas
    private Long proximoId = 8L;

    // --------------------------------------------------------
    //  GET /vagas
    //  Retorna todas as vagas cadastradas
    // --------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<Vaga>> listarTodas() {
        return ResponseEntity.ok(vagas);
    }

    // --------------------------------------------------------
    //  GET /vagas/{id}
    //  Busca uma vaga específica pelo ID
    // --------------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<Vaga> buscarPorId(@PathVariable Long id) {
        Optional<Vaga> vaga = vagas.stream()
            .filter(v -> v.getId().equals(id))
            .findFirst();

        return vaga
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // --------------------------------------------------------
    //  GET /vagas/empresa/{idEmpresa}
    //  Retorna todas as vagas de uma empresa específica
    // --------------------------------------------------------
    /*
     * Este é um endpoint de FILTRO — não busca pelo ID da vaga,
     * mas sim pelo ID da empresa. Útil para ver quais vagas cada
     * empresa publicou.
     *
     * Exemplo: GET /vagas/empresa/1 → vagas da "Empresa Alfa LTDA"
     */
    @GetMapping("/empresa/{idEmpresa}")
    public ResponseEntity<List<Vaga>> listarPorEmpresa(@PathVariable Long idEmpresa) {
        List<Vaga> vagasDaEmpresa = vagas.stream()
            .filter(v -> v.getIdEmpresa().equals(idEmpresa))
            .toList(); // Coleta os resultados em uma nova lista
        return ResponseEntity.ok(vagasDaEmpresa);
    }

    // --------------------------------------------------------
    //  POST /vagas
    //  Cria uma nova vaga de emprego
    // --------------------------------------------------------
    /*
     * JSON de exemplo para criar uma vaga:
     *   {
     *     "titulo": "Analista de QA",
     *     "descricao": "Testes manuais e automatizados.",
     *     "publicacao": "2025-11-01",
     *     "ativo": true,
     *     "idEmpresa": 3
     *   }
     */
    @PostMapping
    public ResponseEntity<Vaga> criar(@RequestBody Vaga novaVaga) {
        novaVaga.setId(proximoId++);
        vagas.add(novaVaga);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaVaga);
    }

    // --------------------------------------------------------
    //  PUT /vagas/{id}
    //  Atualiza todos os dados de uma vaga existente
    // --------------------------------------------------------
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

    // --------------------------------------------------------
    //  DELETE /vagas/{id}
    //  Remove uma vaga pelo ID
    // --------------------------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean removida = vagas.removeIf(v -> v.getId().equals(id));
        if (removida) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
