package br.mackenzie.webservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * ============================================================
 *  PONTO DE ENTRADA DA APLICAÇÃO SPRING BOOT
 * ============================================================
 *
 * O que é Spring Boot?
 *   Spring Boot é um framework Java que facilita a criação de
 *   aplicações web e APIs REST. Ele já vem configurado com um
 *   servidor embutido (Tomcat), então você não precisa instalar
 *   nada separado — basta rodar a classe main abaixo.
 *
 * O que é uma API REST?
 *   REST (Representational State Transfer) é um estilo de
 *   arquitetura para criar serviços web. Usamos os verbos HTTP:
 *     GET    → buscar dados
 *     POST   → criar um novo recurso
 *     PUT    → atualizar um recurso existente
 *     DELETE → remover um recurso
 *
 * @SpringBootApplication
 *   Essa anotação ativa três coisas de uma vez:
 *     1. @Configuration      → permite definir configurações Java
 *     2. @EnableAutoConfig   → configura automaticamente o projeto
 *     3. @ComponentScan      → varre o pacote em busca de Controllers
 * ============================================================
 */
@SpringBootApplication
public class WebserviceApplication {

    public static void main(String[] args) {
        // Inicia o servidor Spring Boot na porta 8080 (padrão)
        // Depois de rodar, acesse: http://localhost:8080
        SpringApplication.run(WebserviceApplication.class, args);
    }
}
