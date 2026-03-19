# Desafio: Padrão de Projeto com Spring 🚀

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white) ![Swagger](https://img.shields.io/badge/-Swagger-%23C0E218?style=for-the-badge&logo=swagger&logoColor=black) ![Java Study](https://img.shields.io/badge/Estudo-Java_Core-yellow?style=for-the-badge&logo=java)
![DIO](https://img.shields.io/badge/Origem-Digital_Innovation_One-EE2E5D?style=for-the-badge) ![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)

Este repositório contém uma aplicação **Spring Boot Web API** desenvolvida para demonstrar a implementação de padrões de projeto (GoF), tratamento global de exceções e documentação de APIs Rest.

O projeto simula um sistema de gerenciamento de usuários, focando na organização de código e na separação de responsabilidades entre as camadas de *Controller, Model* e *Repository*.
  
---  

| **Categoria** |                                                  **Detalhes**                                                  |  
| ----------------- |:--------------------------------------------------------------------------------------------------------------:|  
| **Autor** | [Thiago Cardoso](https://github.com/thnocard36)                                 |  
| **Professor / Instrutor** | [Prof° José Junior](https://github.com/juniorjrjl)<br/>[Prof° Venilton FalvoJr](https://github.com/falvojr)<br/>[Prof° Gleyson Sampaio](https://github.com/glysns) |  

  
---  


## 🛠️ Tecnologias e Ferramentas

* **Java 17+** (Utilizando recursos modernos como **Records**)
* **Spring Boot 3**
* **Spring Web** (Rest API)
* **SpringDoc OpenAPI (Swagger)** (Documentação interativa)
* **Jakarta Persistence**

---    

## 🏗️ Estrutura do Projeto

A aplicação está dividida nos seguintes pacotes:

- `controller`: Expõe os endpoints da API (User e Welcome).
- `model`: Define as entidades de negócio (`Users`).
- `repository`: Gerencia a lógica de persistência e simulação de dados.
- `handler`: Centraliza o tratamento de erros com `@RestControllerAdvice`.
- `docs`: Configurações de personalização do Swagger/OpenAPI.

---    

## 📡 Endpoints da API

| Método | Endpoint | Descrição |  
| :--- | :--- | :--- |  
| **GET** | `/` | Mensagem de boas-vindas do sistema. |  
| **GET** | `/users` | Retorna a lista completa de usuários. |  
| **GET** | `/users/{username}` | Busca um usuário específico pelo nome. |  
| **POST** | `/users` | Cadastra um novo usuário. |  
| **PUT** | `/users` | Atualiza os dados de um usuário. |  
| **DELETE** | `/users/{idUser}` | Remove um usuário pelo ID. |  

---    

## 🛡️ Tratamento de Exceções

O projeto utiliza um **Global Error Handler** (`GlobalExcepterHand`) para capturar falhas de negócio e erros internos, retornando respostas padronizadas em JSON. Isso evita a exposição de detalhes técnicos do servidor (stacktrace) para o usuário final.

--- 

## 📖 Como Visualizar a Documentação

Com a aplicação rodando, a documentação interativa (Swagger) pode ser acessada através do endereço:  
`http://localhost:8080/swagger-ui.html`
  
---  

## ⚖️ Licença

Este projeto está sob a licença MIT. Isso significa que você pode copiar, modificar e distribuir o código, desde que inclua o aviso de copyright original.