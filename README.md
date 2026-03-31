# LOLStatus - Backend

Sistema backend desenvolvido com **Spring Boot** para cadastro e gerenciamento de **campeões, jogadores e builds** do jogo League of Legends.

O projeto foi desenvolvido como atividade acadêmica, seguindo o padrão arquitetural estudado em sala, com foco em operações CRUD, organização em camadas e integração com banco de dados PostgreSQL.

---

## Sobre o Projeto

O **LOLStatus** é uma API REST criada para gerenciar informações de:

- Campeões
- Jogadores
- Builds

O sistema permite realizar as operações básicas de cadastro, consulta, listagem, atualização e exclusão de registros.

O projeto foi desenvolvido com base no padrão **Repository**, conforme apresentado em aula, utilizando separação em camadas para melhorar a organização do código.

---

## Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Insomnia
- Visual Paradigm / UML

---

## Arquitetura do Projeto

O sistema foi organizado em camadas, seguindo o padrão arquitetural utilizado em sala:

- **Controller**: responsável por receber as requisições HTTP
- **Repository**: responsável pelo acesso ao banco de dados
- **Model**: responsável pelas entidades do sistema
- **Exception**: responsável pelo tratamento de exceções de registro não encontrado

---

## Estrutura do Projeto

```text
src/main/java/com/br
├── controller
│   ├── BuildController.java
│   ├── CampeaoController.java
│   └── JogadorController.java
├── exception
│   └── ResourceNotFoundException.java
├── model
│   ├── Build.java
│   ├── Campeao.java
│   └── Jogador.java
├── repository
│   ├── BuildRepository.java
│   ├── CampeaoRepository.java
│   └── JogadorRepository.java
└── LolstatusApplication.java