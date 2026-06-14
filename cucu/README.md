# Biblioteca (Spring Boot)

Resumo rápido
- Aplicação web simples para gerenciar livros e empréstimos.
- Interface SPA em `src/main/resources/templates/index.html` (Thymeleaf serving static HTML+JS).
- API REST para `Book` e `Loan` em `src/main/java/com/example/library/controller`.

Tecnologias
- Java 17
- Spring Boot 3.1.6 (Spring Web, Spring Data JPA, Thymeleaf)
- Hibernate ORM 6
- Banco de dados: MySQL (configuração padrão do projeto). Opcionalmente pode usar H2 em memória para testes.
- Build: Maven

Arquitetura e arquivos principais
- `com.example.library.model` — entidades JPA:
  - `Book.java` — título, autor, isbn, `quantity` (Integer) e `available` (boolean).
  - `Loan.java` — referência `@ManyToOne` para `Book`, `borrower`, `loanDate`, `dueDate`, `returned`.

- `com.example.library.repository` — interfaces `JpaRepository`:
  - `BookRepository.java` e `LoanRepository.java` — acesso ao banco.

- `com.example.library.service` — lógica de negócio:
  - `BookService.java` — listar, salvar, atualizar, excluir; garante `quantity` e `available`.
  - `LoanService.java` — emprestar/devolver, atualiza `quantity` do livro.

- `com.example.library.controller` — endpoints HTTP:
  - `BookRestController.java` — API REST em `/api/books` com GET (lista), POST (criar), GET /{id}, PUT /{id} (atualizar), DELETE /{id} (excluir).
  - `LoanRestController.java` — API REST em `/api/loans` com operações de empréstimo e devolução.
  - `HomeController.java` — direciona a raiz `/` para o template `index`.

- `src/main/resources/templates/index.html` — SPA que consome os endpoints `/api/books` e `/api/loans`.

Configuração e variáveis
- Porta da aplicação: `server.port=8081` (definida em `src/main/resources/application.properties`).
- Datasource (exemplo no projeto):
  ```properties
  spring.datasource.url=jdbc:mysql://localhost:3306/librarydb?useSSL=false&serverTimezone=UTC
  spring.datasource.username=root
  spring.datasource.password=
  spring.jpa.hibernate.ddl-auto=update
  server.port=8081
  ```
- Observações:
  - `spring.jpa.hibernate.ddl-auto=update` cria/atualiza tabelas automaticamente (somente para desenvolvimento).
  - Se o MySQL não estiver disponível, a aplicação falhará ao iniciar; veja seção "Alternativa: H2".

Como rodar localmente
Pré-requisitos: Java 17, Maven, (opcional) MySQL rodando em `localhost:3306` com database `librarydb` criado e usuário configurado.

1) Build (gera o jar):
```powershell
cd "C:\Users\User\Downloads\Nova pasta\cucu"
mvn -DskipTests package
```

2) Executar com Maven (modo desenvolvimento):
```powershell
mvn -DskipTests spring-boot:run
```

3) Executar o JAR empacotado:
```powershell
java -jar target\library-0.0.1-SNAPSHOT.jar
```

Parar a aplicação
- Se iniciou pelo terminal: pressione `Ctrl+C` no terminal onde o processo está rodando.
- Se precisar matar pelo PID no Windows (ex.: 8736):
```powershell
taskkill /PID 8736 /F
```

Endpoints úteis
- UI: http://localhost:8081/
- Books (REST):
  - `GET /api/books` — lista livros
  - `POST /api/books` — cria livro (JSON)
  - `GET /api/books/{id}` — obtém livro
  - `PUT /api/books/{id}` — atualiza livro
  - `DELETE /api/books/{id}` — exclui livro
- Loans (REST): consulte `LoanRestController` para parâmetros (ex.: `POST /api/loans?bookId=...&borrower=...&days=...`).

Testes manuais rápidos (UI)
- Abra `http://localhost:8081/` e use as abas:
  - "Cadastrar livro" — criar novo livro (campo `Quantidade`).
  - "Início" — lista todos os livros com `Quantidade` e `Estado` e botões **Editar**, **Excluir**, **Emprestar**.
  - "Empréstimos" — emprestar e devolver livros; a ação atualiza `quantity`.

Alternativa: usar H2 (testes sem MySQL)
- Para testar sem MySQL, substitua as configurações de datasource em `src/main/resources/application.properties` por:
  ```properties
  spring.datasource.url=jdbc:h2:mem:librarydb
  spring.datasource.driverClassName=org.h2.Driver
  spring.datasource.username=sa
  spring.datasource.password=
  spring.jpa.hibernate.ddl-auto=create-drop
  server.port=8081
  ```
- Em seguida execute `mvn -DskipTests spring-boot:run`.

Observações finais e boas práticas
- Não use `ddl-auto=update` em produção — use migrações (Flyway/Liquibase).
- Proteja endpoints com autenticação e habilite CSRF quando exposto publicamente.
- Validações adicionais podem ser adicionadas nos controllers e services para tratar entradas inválidas.

