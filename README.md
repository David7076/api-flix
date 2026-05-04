# ApiFlix

API REST em Spring Boot para cadastro de filmes e produtoras.

## 1. Pre-requisitos

- Docker Desktop instalado e em execucao
- Java 25 (JDK)
- Maven Wrapper do projeto (`mvnw` / `mvnw.cmd`)

## 2. Como subir o banco MySQL com Docker (obrigatorio)

Execute os comandos abaixo no terminal.

### 2.1. (Opcional) remover container antigo com mesmo nome

```powershell
docker rm -f mysql
```

### 2.2. Subir o MySQL

```powershell
docker run -d --name mysql --rm -e MYSQL_ROOT_PASSWORD=root_pwd -e MYSQL_USER=new_user -e MYSQL_PASSWORD=my_pwd -p 3306:3306 mysql:8.0
```

### 2.3. Verificar se o container esta rodando

```powershell
docker ps
docker logs mysql
```

## 3. Como rodar a aplicacao

No diretorio raiz do projeto:

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

### Linux/macOS

```bash
./mvnw spring-boot:run
```

A aplicacao sobe em:

- `http://localhost:8080`

## 4. Banco e conexao usados pela aplicacao

Configuracao atual em `src/main/resources/application.properties`:

- URL: `jdbc:mysql://localhost:3306/api?createDatabaseIfNotExist=true`
- Usuario: `root`
- Senha: `root_pwd`
- `spring.jpa.hibernate.ddl-auto=update`

Com essa configuracao, o schema `api` e as tabelas sao criados/atualizados automaticamente na primeira inicializacao da API.

## 5. Inserir registros de teste no banco

Depois que o container estiver ativo, execute:

```powershell
docker exec mysql mysql -uroot -proot_pwd -e "USE api; INSERT INTO produtoras (id, ano_criacao, avaliacao, numero_filmes_produzido, produtora) VALUES (1, 1994, 9, 120, 'Pixar'), (2, 1923, 8, 300, 'Disney'), (3, 1998, 9, 80, 'DreamWorks') ON DUPLICATE KEY UPDATE ano_criacao=VALUES(ano_criacao), avaliacao=VALUES(avaliacao), numero_filmes_produzido=VALUES(numero_filmes_produzido), produtora=VALUES(produtora); INSERT INTO filmes (id, categoria, nome, numero_likes, produtora) VALUES (1, 'Animacao', 'Toy Story', 1500, 'Pixar'), (2, 'Fantasia', 'Frozen', 1800, 'Disney'), (3, 'Animacao', 'Shrek', 2000, 'DreamWorks') ON DUPLICATE KEY UPDATE categoria=VALUES(categoria), nome=VALUES(nome), numero_likes=VALUES(numero_likes), produtora=VALUES(produtora);"
```

Para conferir:

```powershell
docker exec mysql mysql -uroot -proot_pwd -e "USE api; SELECT * FROM produtoras; SELECT * FROM filmes;"
```

## 6. Endpoints para teste rapido

### Filmes

- `GET /api/V1/filmes`
- `GET /api/V1/filmes/{id}`
- `POST /api/V1/filmes`
- `PUT /api/V1/filmes/{id}`
- `DELETE /api/V1/filmes/{id}`

Exemplo de POST:

```bash
curl -X POST http://localhost:8080/api/V1/filmes \
  -H "Content-Type: application/json" \
  -d '{"id":10,"nome":"Avatar","categoria":"Ficcao","numeroLikes":2500,"produtora":"20th Century"}'
```

### Produtoras

- `GET /produtora`
- `GET /produtora/{id}`
- `POST /produtora`
- `PUT /produtora/{id}`
- `DELETE /produtora/{id}`

Exemplo de POST:

```bash
curl -X POST http://localhost:8080/produtora \
  -H "Content-Type: application/json" \
  -d '{"id":10,"produtora":"Warner","numeroFilmesProduzido":200,"avaliacao":8,"anoCriacao":1923}'
```

## 7. Swagger / OpenAPI

Com a API rodando:

- `http://localhost:8080/`

## 8. Troubleshooting rapido

### Erro: container name "/mysql" is already in use

```powershell
docker rm -f mysql
```

### API nao conecta no banco

- Confirme se `docker ps` mostra o container `mysql` ativo.
- Confirme se a porta `3306` esta livre no host.
- Confirme usuario/senha no `application.properties`.
