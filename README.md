# JPA Aula 2 - POO II

Aplicacao Maven com Hibernate JPA e PostgreSQL para persistencia de editora, autor, livro e relacionamento N:M entre livro e autor.

## Tecnologias utilizadas

- Java 21
- Maven
- Hibernate ORM
- Jakarta Persistence API
- PostgreSQL

## Como testar o projeto

### 1. Clonar o repositorio

```bash
git clone <url-do-repositorio>
cd JPA-aula2_poo
```

### 2. Iniciar o PostgreSQL

No Fedora:

```bash
sudo systemctl start postgresql
```

Opcionalmente, para iniciar automaticamente com o sistema:

```bash
sudo systemctl enable postgresql
```

### 3. Criar o banco de dados

Entrar no PostgreSQL:

```bash
sudo -u postgres psql
```

Criar e acessar o banco:

```sql
CREATE DATABASE jpa;
\c jpa
```

### 4. Criar as tabelas

Executar os comandos abaixo:

```sql
CREATE TABLE editora (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL
);

CREATE TABLE autor (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL
);

CREATE TABLE livro (
    id SERIAL PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    editora_id INTEGER,
    CONSTRAINT fk_livro_editora FOREIGN KEY (editora_id) REFERENCES editora(id)
);

CREATE TABLE livro_autor (
    livro_id INTEGER NOT NULL,
    autor_id INTEGER NOT NULL,
    PRIMARY KEY (livro_id, autor_id),
    CONSTRAINT fk_livro FOREIGN KEY (livro_id) REFERENCES livro(id),
    CONSTRAINT fk_autor FOREIGN KEY (autor_id) REFERENCES autor(id)
);
```

### 5. Configurar a senha do PostgreSQL

No mesmo terminal do `psql`, definir a senha do usuario `postgres`:

```sql
ALTER USER postgres WITH PASSWORD 'aluno';
```

Sair do `psql`:

```sql
\q
```

### 6. Conferir a configuracao do projeto

O arquivo de conexao esta em:

```text
src/main/resources/META-INF/persistence.xml
```

Configuracao utilizada:

```xml
<property name="jakarta.persistence.jdbc.url" value="jdbc:postgresql://localhost:5432/jpa"/>
<property name="jakarta.persistence.jdbc.user" value="postgres"/>
<property name="jakarta.persistence.jdbc.password" value="aluno"/>
```

Se necessario, ajustar o usuario, senha ou nome do banco nesse arquivo.

### 7. Compilar o projeto

```bash
mvn clean compile
```

### 8. Executar a aplicacao

```bash
mvn exec:java
```

## Resultado esperado

Ao executar, a aplicacao grava no banco:

- 2 autores
- 1 editora
- 1 livro
- 2 registros de associacao na tabela `livro_autor`

Em seguida, a aplicacao consulta os dados e imprime uma saida semelhante a:

```text
Livro: 1984
Editora: Companhia das Letras
Autor: George Orwell
Autor: Aldous Huxley
```

## Observacoes

- O projeto utiliza `hibernate.hbm2ddl.auto=validate`, portanto as tabelas precisam existir antes da execucao.
- O projeto foi testado com PostgreSQL local na porta `5432`.
- Caso o PostgreSQL nao esteja em execucao, a aplicacao nao conseguira abrir conexao com o banco.
