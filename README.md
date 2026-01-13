# 🚀 Projeto Demo – Spring Boot + JPA + PostgreSQL

Projeto desenvolvido para estudo e prática dos principais conceitos do **Spring Boot**, com foco em organização de código, boas práticas e visão de QA.



## 📚 Conceitos Trabalhados

- Injeção de Dependência  
- Configuration Properties  
- ORM com JPA e Hibernate  
- API REST  
- DTOs e Mapper  
- Integração com PostgreSQL  


## 🛠️ Tecnologias Utilizadas

- Java 17 (Temurin)  
- Spring Boot 4.0.1  
- Spring Web  
- Spring Data JPA  
- PostgreSQL  
- Maven  
- Hibernate  
- Docker (opcional para banco de dados)  



## 📂 Estrutura do Projeto

src/main/java/com/exemplo/demo
├── controller
├── service
├── repository
├── entity
├── dto
├── mapper
├── config
└── DemoApplication.java




## 📌 Funcionalidades

- Criar mensagens no banco de dados  
- Listar mensagens salvas  
- Uso de DTO para entrada e saída  
- Separação clara de responsabilidades  
- Persistência automática via JPA  



## 🔁 Endpoints

### ➕ Criar mensagem

**POST** `/mensagens`

```json
 {
   "texto": "Spring Boot está vivo 🚀"
 }
```

## 📄 Listar mensagens

**GET** `/mensagens`

```json
 [
   {
     "id": 1,
     "texto": "Spring Boot está vivo 🚀"
   }
 ]
```

## 🗄️ Banco de Dados
- PostgreSQL
- A tabela é criada automaticamente pelo Hibernate

```sql
 select * from mensagem;
```

## ▶️ Como Executar o Projeto

1️⃣ Clonar o repositório

```bash
 git clone https://github.com/seu-usuario/seu-repositorio.git
```

2️⃣ Entrar no projeto

```bash
 cd demo
```

3️⃣ Executar o projeto

```bash
 ./mvnw spring-boot:run
```

## 🧪 Visão QA

- DTO separa entrada e saída de dados
- Service concentra regra de negócio
- Repository abstrai o acesso ao banco
- Controller expõe apenas o necessário
- Código organizado, legível e testável

## ✍️ Autora
Lêda Trindade
Desenvolvedora em formação • Java • Spring Boot
> _“Spring Boot está vivo 🚀”_
