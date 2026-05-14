package br.mackenzie.webservice.controller;

import br.mackenzie.webservice.model.Estudante;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/*
 * ============================================================
 *  CONTROLLER: EstudanteController
 * ============================================================
 *
 * Gerencia o recurso ESTUDANTE no Web Service REST.
 * URL base: http://localhost:8080/estudantes
 *
 * Endpoints disponíveis:
 *   GET    /estudantes          → lista todos os estudantes
 *   GET    /estudantes/{id}     → busca estudante pelo ID
 *   POST   /estudantes          → cria novo estudante
 *   PUT    /estudantes/{id}     → atualiza estudante existente
 *   DELETE /estudantes/{id}     → remove estudante
 *
 * Por que usamos ResponseEntity?
 *   ResponseEntity permite controlar tanto o STATUS HTTP da resposta
 *   (200, 201, 404, etc.) quanto o CORPO (os dados JSON).
 *   Isso é importante porque uma API REST bem feita usa os códigos
 *   HTTP corretos para comunicar o resultado da operação.
 * ============================================================
 */
@RestController
@RequestMapping("/estudantes")
public class EstudanteController {

    /*
     * Lista em memória inicializada com os 10 estudantes do enunciado.
     * LocalDate.of(ano, mês, dia) cria uma data sem hora.
     */
    private List<Estudante> estudantes = new ArrayList<>(List.of(
        new Estudante(1L,  "Ana Paula Souza",      "ana.souza@email.com",           LocalDate.of(2002, 3,  15), 2020),
        new Estudante(2L,  "Carlos Henrique Lima",  "carlos.lima@email.com",         LocalDate.of(2001, 10, 22), 2019),
        new Estudante(3L,  "Fernanda Oliveira",     "fernanda.oliveira@email.com",   LocalDate.of(2003, 7,   5), 2021),
        new Estudante(4L,  "Lucas Pereira",         "lucas.pereira@email.com",       LocalDate.of(2002, 4,  11), 2020),
        new Estudante(5L,  "Gabriela Martins",      "gabriela.martins@email.com",    LocalDate.of(2001, 12, 25), 2019),
        new Estudante(6L,  "Rafael Costa",          "rafael.costa@email.com",        LocalDate.of(2000, 9,  13), 2018),
        new Estudante(7L,  "Juliana Silva",         "juliana.silva@email.com",       LocalDate.of(2002, 6,  18), 2020),
        new Estudante(8L,  "Marcos Vinicius",       "marcos.vinicius@email.com",     LocalDate.of(2003, 1,  30), 2021),
        new Estudante(9L,  "Camila Azevedo",        "camila.azevedo@email.com",      LocalDate.of(2001, 11,  8), 2019),
        new Estudante(10L, "Felipe Cardoso",        "felipe.cardoso@email.com",      LocalDate.of(2000, 8,  27), 2018)
    ));

    // Próximo ID disponível para novos cadastros
    private Long proximoId = 11L;

    // --------------------------------------------------------
    //  GET /estudantes
    //  Lista todos os estudantes cadastrados
    // --------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<Estudante>> listarTodos() {
        return ResponseEntity.ok(estudantes);
    }

    // --------------------------------------------------------
    //  GET /estudantes/{id}
    //  Busca um estudante específico pelo ID
    // --------------------------------------------------------
    /*
     * stream() → transforma a lista em um "fluxo" de dados
     * filter()  → filtra apenas o elemento com o ID correto
     * findFirst() → pega o primeiro (e único) resultado
     * Optional   → encapsula o resultado, podendo ser vazio
     */
    @GetMapping("/{id}")
    public ResponseEntity<Estudante> buscarPorId(@PathVariable Long id) {
        Optional<Estudante> estudante = estudantes.stream()
            .filter(e -> e.getId().equals(id))
            .findFirst();

        return estudante
            .map(ResponseEntity::ok)                    // 200 OK se encontrado
            .orElse(ResponseEntity.notFound().build()); // 404 se não encontrado
    }

    // --------------------------------------------------------
    //  POST /estudantes
    //  Cadastra um novo estudante
    // --------------------------------------------------------
    /*
     * O cliente envia um JSON no corpo da requisição, ex:
     *   {
     *     "nome": "João Silva",
     *     "email": "joao@email.com",
     *     "nascimento": "2003-05-20",
     *     "anoIngresso": 2022
     *   }
     * O Spring converte automaticamente esse JSON para um objeto Estudante.
     */
    @PostMapping
    public ResponseEntity<Estudante> criar(@RequestBody Estudante novoEstudante) {
        novoEstudante.setId(proximoId++);
        estudantes.add(novoEstudante);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoEstudante);
    }

    // --------------------------------------------------------
    //  PUT /estudantes/{id}
    //  Atualiza todos os dados de um estudante existente
    // --------------------------------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<Estudante> atualizar(@PathVariable Long id, @RequestBody Estudante dados) {
        for (int i = 0; i < estudantes.size(); i++) {
            if (estudantes.get(i).getId().equals(id)) {
                dados.setId(id); // preserva o ID original
                estudantes.set(i, dados);
                return ResponseEntity.ok(dados);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // --------------------------------------------------------
    //  DELETE /estudantes/{id}
    //  Remove um estudante pelo ID
    // --------------------------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean removido = estudantes.removeIf(e -> e.getId().equals(id));
        if (removido) {
            return ResponseEntity.noContent().build(); // 204 No Content
        }
        return ResponseEntity.notFound().build(); // 404 Not Found
    }
}
