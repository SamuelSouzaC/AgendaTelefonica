# Agenda Telefônica — CRUD Java + MySQL

Projeto acadêmico que implementa uma Agenda Telefônica em Java com persistência em banco de dados MySQL, cobrindo as quatro operações CRUD.

---

## Estrutura do Projeto

```
AgendaTelefonica/
├── src/
│   ├── model/
│   │   └── Contato.java          ← Entidade: nome, telefone, email
│   ├── dao/
│   │   └── ContatoDAO.java       ← Acesso ao banco (SQL puro via JDBC)
│   ├── util/
│   │   └── Conexao.java          ← Gerenciamento da conexão JDBC
│   ├── service/
│   │   └── AgendaTelefonica.java ← Regras de negócio e validações
│   └── view/
│       └── AgendaTeste.java      ← Menu interativo no console (main)
└── banco.sql                     ← Script de criação e população do banco
```

---

## Pré-requisitos

| Ferramenta | Versão mínima |
|---|---|
| Java JDK | 17+ |
| MySQL | 5.7+ / 8.x |
| mysql-connector-j | 8.x (driver JDBC) |

---

## Como Configurar

### 1. Importar o banco de dados

Abra o MySQL Workbench (ou terminal) e execute:

```sql
SOURCE /caminho/para/banco.sql;
```

Ou via terminal:

```bash
mysql -u root -p < banco.sql
```

### 2. Ajustar credenciais

Abra `src/util/Conexao.java` e edite:

```java
private static final String URL     = "jdbc:mysql://localhost:3306/agenda_telefonica";
private static final String USUARIO = "root";
private static final String SENHA   = "sua_senha_aqui";
```

### 3. Adicionar o Driver JDBC

Baixe o `mysql-connector-j-8.x.x.jar` em https://dev.mysql.com/downloads/connector/j/

**No Eclipse:**  
Projeto → Properties → Java Build Path → Libraries → Add External JARs → selecione o .jar

**No IntelliJ IDEA:**  
File → Project Structure → Modules → Dependencies → + → JARs → selecione o .jar

### 4. Compilar e Executar

Defina `view/AgendaTeste.java` como classe principal e execute.

---

## Funcionalidades (Menu)

| Opção | Operação | Descrição |
|---|---|---|
| 1 | **CREATE** | Adiciona novo contato (nome, telefone, email) |
| 2 | **DELETE** | Remove contato pelo nome |
| 3 | **READ** | Busca contato por nome (parcial) |
| 4 | **READ ALL** | Lista todos os contatos cadastrados |
| 5 | **UPDATE** | Atualiza dados de um contato existente |
| 6 | Sair | Encerra a aplicação |

---

## Tratamento de Exceções

- Campo obrigatório vazio → `IllegalArgumentException` com mensagem descritiva
- E-mail sem `@` → validado na camada de serviço
- Nome duplicado → verificado antes de inserir
- Contato inexistente → mensagem clara ao usuário
- Erro de banco → `SQLException` capturada e exibida sem travar a aplicação

---

## Arquitetura em Camadas

```
View (AgendaTeste)
  │  menu + entrada do usuário
  ▼
Service (AgendaTelefonica)
  │  validações e regras de negócio
  ▼
DAO (ContatoDAO)
  │  SQL: INSERT / SELECT / UPDATE / DELETE
  ▼
Util (Conexao)
  │  JDBC → MySQL
  ▼
Banco de Dados (agenda_telefonica)
```
