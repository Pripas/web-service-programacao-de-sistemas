package br.mackenzie.webservice.controller;

import br.mackenzie.webservice.model.Empresa;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/*
 * ============================================================
 *  CONTROLLER: EmpresaController
 * ============================================================
 *
 * O que é um Controller?
 *   O Controller é a classe responsável por RECEBER as requisições
 *   HTTP que chegam ao servidor e RETORNAR as respostas. É aqui que
 *   definimos o que acontece quando alguém chama nossa API.
 *
 * Anotações principais:
 *
 *   @RestController
 *     Combina @Controller + @ResponseBody. Significa que esta classe
 *     vai tratar requisições HTTP e retornar dados diretamente em JSON
 *     (não uma página HTML).
 *
 *   @RequestMapping("/empresas")
 *     Define a URL base para todos os endpoints desta classe.
 *     Todas as rotas aqui começam com: http://localhost:8080/empresas
 *
 * Padrão REST para o recurso Empresa:
 *   GET    /empresas          → listar todas as empresas
 *   GET    /empresas/{id}     → buscar empresa pelo ID
 *   POST   /empresas          → criar nova empresa
 *   PUT    /empresas/{id}     → atualizar empresa existente
 *   DELETE /empresas/{id}     → remover empresa
 * ============================================================
 */
@RestController
@RequestMapping("/empresas")
public class EmpresaController {

    /*
     * Lista em memória que armazena os dados das empresas.
     * Como não usamos banco de dados, os dados ficam aqui enquanto
     * o servidor estiver rodando. Ao reiniciar, voltam ao estado inicial.
     */
    private List<Empresa> empresas = new ArrayList<>(List.of(
        new Empresa(1L, "Empresa Alfa LTDA",    "12.345.678/0001-90", "contato@empresa-alfa.com"),
        new Empresa(2L, "Beta Comércio ME",      "98.765.432/0001-10", "beta@comercio.com"),
        new Empresa(3L, "Gamma Serviços S.A.",   "11.222.333/0001-44", "servicos@gamma.com"),
        new Empresa(4L, "Delta Engenharia",      "22.333.444/0001-55", "contato@deltaeng.com"),
        new Empresa(5L, "Epsilon Digital",       "33.444.555/0001-66", "email@epsilondigital.com")
    ));

    // Contador para gerar IDs únicos automaticamente ao criar novos registros
    private Long proximoId = 6L;

    // --------------------------------------------------------
    //  GET /empresas
    //  Retorna a lista completa de empresas
    // --------------------------------------------------------
    /*
     * @GetMapping → responde ao verbo HTTP GET
     * ResponseEntity<List<Empresa>> → retorna uma resposta HTTP completa
     *   contendo o status (200 OK) e o corpo (lista de empresas em JSON)
     */
    @GetMapping
    public ResponseEntity<List<Empresa>> listarTodas() {
        // HTTP 200 OK + corpo com a lista de empresas convertida para JSON
        return ResponseEntity.ok(empresas);
    }

    // --------------------------------------------------------
    //  GET /empresas/{id}
    //  Retorna uma única empresa pelo ID informado na URL
    // --------------------------------------------------------
    /*
     * @PathVariable Long id → captura o {id} da URL e transforma em Long.
     * Exemplo: GET /empresas/3  →  id = 3
     *
     * Optional<Empresa> → representa um valor que pode ou não existir.
     * Evita NullPointerException quando o ID não é encontrado.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Empresa> buscarPorId(@PathVariable Long id) {
        Optional<Empresa> empresa = empresas.stream()
            .filter(e -> e.getId().equals(id))
            .findFirst();

        if (empresa.isPresent()) {
            // 200 OK → empresa encontrada
            return ResponseEntity.ok(empresa.get());
        } else {
            // 404 Not Found → nenhuma empresa com este ID
            return ResponseEntity.notFound().build();
        }
    }

    // --------------------------------------------------------
    //  POST /empresas
    //  Cria uma nova empresa com os dados enviados no corpo JSON
    // --------------------------------------------------------
    /*
     * @RequestBody Empresa novaEmpresa
     *   O Spring lê o JSON enviado no corpo da requisição e
     *   converte automaticamente para um objeto Empresa.
     *
     * Exemplo de JSON enviado pelo cliente:
     *   {
     *     "nome": "Nova Empresa",
     *     "cnpj": "11.111.111/0001-11",
     *     "emailContato": "nova@empresa.com"
     *   }
     *
     * @ResponseStatus(HttpStatus.CREATED)
     *   Retorna HTTP 201 Created em vez de 200 OK.
     *   O código 201 indica que um novo recurso foi criado com sucesso.
     */
    @PostMapping
    public ResponseEntity<Empresa> criar(@RequestBody Empresa novaEmpresa) {
        // Gera um ID único para a nova empresa
        novaEmpresa.setId(proximoId++);
        // Adiciona à lista em memória
        empresas.add(novaEmpresa);
        // Retorna 201 Created com o objeto criado (incluindo o ID gerado)
        return ResponseEntity.status(HttpStatus.CREATED).body(novaEmpresa);
    }

    // --------------------------------------------------------
    //  PUT /empresas/{id}
    //  Atualiza completamente uma empresa existente
    // --------------------------------------------------------
    /*
     * PUT substitui TODOS os dados do recurso existente pelos novos dados.
     * Se o ID não existir, retorna 404.
     *
     * @PathVariable Long id    → ID da empresa a atualizar (vem da URL)
     * @RequestBody Empresa dados → novos dados (vêm do corpo JSON)
     */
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
        // 404 Not Found se o ID não existe
        return ResponseEntity.notFound().build();
    }

    // --------------------------------------------------------
    //  DELETE /empresas/{id}
    //  Remove uma empresa pelo ID
    // --------------------------------------------------------
    /*
     * removeIf() percorre a lista e remove o elemento que satisfaz
     * a condição (o ID bate com o ID informado).
     *
     * HTTP 204 No Content → operação bem-sucedida, sem corpo de resposta.
     * HTTP 404 Not Found  → ID não encontrado, nada foi removido.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean removida = empresas.removeIf(e -> e.getId().equals(id));

        if (removida) {
            // 204 No Content → removido com sucesso
            return ResponseEntity.noContent().build();
        } else {
            // 404 Not Found → empresa com este ID não existe
            return ResponseEntity.notFound().build();
        }
    }
}
