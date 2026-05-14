package br.mackenzie.webservice.model;

/*
 * ============================================================
 *  MODEL: Empresa
 * ============================================================
 *
 * O que é um Model (ou Entidade)?
 *   Um Model é uma classe Java que representa um objeto do mundo
 *   real. Aqui, "Empresa" representa uma empresa cadastrada no
 *   sistema. Cada campo da classe vira um campo no JSON que a
 *   API envia e recebe.
 *
 * Exemplo de JSON que esta classe representa:
 *   {
 *     "id": 1,
 *     "nome": "Empresa Alfa LTDA",
 *     "cnpj": "12.345.678/0001-90",
 *     "emailContato": "contato@empresa-alfa.com"
 *   }
 *
 * Nota: Neste projeto NÃO usamos banco de dados (JPA).
 *   Os dados ficam em listas na memória RAM enquanto o servidor
 *   estiver rodando. Se reiniciar o servidor, os dados voltam
 *   ao estado inicial definido no Controller.
 * ============================================================
 */
public class Empresa {

    // Identificador único da empresa (chave primária em memória)
    private Long id;

    // Nome fantasia ou razão social da empresa
    private String nome;

    // CNPJ no formato xx.xxx.xxx/xxxx-xx
    private String cnpj;

    // E-mail de contato da empresa
    private String emailContato;

    // --------------------------------------------------------
    // Construtores
    // --------------------------------------------------------

    // Construtor vazio — necessário para o Spring deserializar o JSON
    // (quando o cliente envia um POST/PUT, o Spring cria um objeto vazio
    //  e depois preenche os campos usando os setters abaixo)
    public Empresa() {}

    // Construtor completo — usado para criar objetos já preenchidos
    public Empresa(Long id, String nome, String cnpj, String emailContato) {
        this.id = id;
        this.nome = nome;
        this.cnpj = cnpj;
        this.emailContato = emailContato;
    }

    // --------------------------------------------------------
    // Getters e Setters
    // --------------------------------------------------------
    // O Spring usa os getters para converter o objeto Java em JSON
    // e os setters para converter o JSON em objeto Java.
    // Esse processo se chama "serialização/deserialização".

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getEmailContato() { return emailContato; }
    public void setEmailContato(String emailContato) { this.emailContato = emailContato; }
}
