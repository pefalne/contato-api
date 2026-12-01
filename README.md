> Repositório migrado de `pedroalves-ads-uninassau` para `pefalne` em 01/12/2026, com todo o histórico de commits.

# 📇 API de Contatos - Spring Boot

[![CI](https://img.shields.io/github/actions/workflow/status/pefalne/contato-api/ci.yml?branch=main&label=CI)](https://github.com/pefalne/contato-api/actions/workflows/ci.yml) [![CodeQL](https://img.shields.io/github/actions/workflow/status/pefalne/contato-api/codeql.yml?branch=main&label=CodeQL)](https://github.com/pefalne/contato-api/actions/workflows/codeql.yml)

Projeto desenvolvido para a disciplina de **Back-End Frameworks**, ministrada pela professora **Juliana Mafra**, no curso de **Análise e Desenvolvimento de Sistemas** da **UNINASSAU Caruaru (3º período B)**.

O objetivo do projeto é implementar uma API REST simples com operações básicas (CRUD).

---

## 🚀 Tecnologias Utilizadas

- Java 17  
- Spring Boot  
- Maven  
- Postman  

---

## 📌 Funcionalidades

A API possui quatro endpoints principais:

| Método | Endpoint   | Descrição                  |
|--------|-----------|---------------------------|
| GET    | /contato  | Lista contatos            |
| POST   | /contato  | Cria um novo contato      |
| PUT    | /contato  | Atualiza um contato       |
| DELETE | /contato  | Remove um contato         |

---

## ▶️ Como Executar o Projeto

1. Clone o repositório:

git clone https://github.com/pedroalves-ads-uninassau/contato-api.git


2. Acesse a pasta do projeto:

cd contato-api


3. Execute o projeto:

mvnw spring-boot:run


4. A API estará disponível em:

http://localhost:8080


---

## 🧪 Testes da API

Os testes foram realizados utilizando o Postman.

---

## 📸 Testes no Postman

### 🔹 GET
![GET](img/get-contato.png)

### 🔹 POST
![POST](img/post-contato.png)

### 🔹 PUT
![PUT](img/put-contato.png)

### 🔹 DELETE
![DELETE](img/delete-contato.png)

---

## 📦 Collection do Postman

### A collection utilizada para testar os endpoints da API está disponível no projeto:

    contato.postman_collection.json

- Para utilizar:

Abra o Postman
Clique em Import
Selecione o arquivo da collection
Execute as requisições

---
## 📁 Estrutura do Projeto


src/
├── main/
│ ├── java/
│ │ └── br.edu.uninassau.contato/
│ │ └── ContatoApplication.java
│ └── resources/
└── test/


---

## 👨‍💻 Autor

Desenvolvido por **Pedro Alves**

---

## 📚 Observação

Este projeto tem fins acadêmicos e foi desenvolvido como parte da Atividade Prática 03 da disciplina de Back-End Frameworks.

---