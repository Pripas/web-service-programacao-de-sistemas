package br.mackenzie.webservice.controller;

import br.mackenzie.webservice.model.Estudante;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/estudantes")
public class EstudanteController {

    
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

    private Long proximoId = 11L;

    @GetMapping
    public ResponseEntity<List<Estudante>> listarTodos() {
        return ResponseEntity.ok(estudantes);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Estudante> buscarPorId(@PathVariable Long id) {
        Optional<Estudante> estudante = estudantes.stream()
            .filter(e -> e.getId().equals(id))
            .findFirst();

        return estudante
            .map(ResponseEntity::ok)                    
            .orElse(ResponseEntity.notFound().build()); 
    }

    @PostMapping
    public ResponseEntity<Estudante> criar(@RequestBody Estudante novoEstudante) {
        novoEstudante.setId(proximoId++);
        estudantes.add(novoEstudante);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoEstudante);
    }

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

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean removido = estudantes.removeIf(e -> e.getId().equals(id));
        if (removido) {
            return ResponseEntity.noContent().build(); 
        }
        return ResponseEntity.notFound().build(); 
    }
}
