# MovieFlix

API REST para cadastro de catálogo de filmes e serviços de streaming, desenvolvida com Java e Spring Boot.

## Sobre o projeto

Plataforma que permite aos usuários descobrir filmes disponíveis em diferentes serviços de streaming. O projeto foi desenvolvido com foco em:

- Organização de conteúdo: categorização eficiente de filmes
- Múltiplos serviços: integração com diversos provedores de streaming
- Segurança: autenticação JWT para proteção dos endpoints

## Arquitetura

O projeto segue arquitetura em camadas:

`src/main/java/com/movieflix/`
- `config/` — Configurações do Spring e Security
- `controller/` — Controllers REST
- `entity/` — Entidades JPA
- `repository/` — Repositórios Spring Data
- `service/` — Regras de negócio
- `exception/` — Exceções customizadas
- `mapper/` — Conversão entre DTOs e entidades

## Funcionalidades

Autenticação e autorização
- Login e registro de usuários
- Autenticação JWT
- Proteção de rotas por perfil de usuário

Gerenciamento de categorias
- CRUD completo de categorias de filmes
- Validação de dados
- Tratamento de dependências

Serviços de streaming
- Cadastro e gestão de provedores
- Associação com filmes
- Validações de integridade

Catálogo de filmes
- Cadastro detalhado de filmes
- Busca por múltiplos critérios
- Associação com categorias e serviços
- Sistema de avaliação

## Configuração

Scripts disponíveis:

- `build.sh` — Compila o projeto e gera o arquivo JAR
- `start.sh` — Inicia a aplicação usando o JAR gerado

### Passo a passo

1. Clone o repositório:

```
git clone [url-do-repositorio]
```

2. Configuração do banco de dados (exemplo PostgreSQL):

```
spring.datasource.url=jdbc:postgresql://localhost:5432/movieflix
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

3. Build do projeto (Unix):

```
./build.sh
```

ou, em Windows (PowerShell/CMD):

```
./mvnw clean package
```

4. Iniciar a aplicação (Unix):

```
./start.sh
```

ou, em Windows:

```
java -jar target/<arquivo>.jar
```

A API ficará disponível em `http://localhost:8080`.

## Documentação da API

Para testar a API, acesse o Swagger em:

```
http://localhost:8080/swagger-ui/index.html
```

### Endpoints

Autenticação

- `POST /movieflix/auth/register` — Registrar novo usuário
- `POST /movieflix/auth/login` — Login de usuário

Categorias

- `POST /movieflix/category` — Criar categoria
- `GET /movieflix/category` — Listar categorias
- `GET /movieflix/category/{id}` — Buscar categoria por ID
- `DELETE /movieflix/category/{id}` — Deletar categoria

Serviços de streaming

- `POST /movieflix/streaming` — Criar serviço
- `GET /movieflix/streaming` — Listar serviços
- `GET /movieflix/streaming/{id}` — Buscar serviço por ID
- `DELETE /movieflix/streaming/{id}` — Deletar serviço

Filmes

- `POST /movieflix/movie` — Criar filme
- `GET /movieflix/movie` — Listar filmes
- `GET /movieflix/movie/{id}` — Buscar filme por ID
- `GET /movieflix/movie/search?category={id}` — Buscar filmes por categoria
- `PUT /movieflix/movie` — Atualizar filme
- `DELETE /movieflix/movie/{id}` — Deletar filme
