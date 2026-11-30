# SistemaHotel — API REST (Spring Boot)

Projeto desenvolvido para o trabalho guiado de **Programação Orientada a Objetos** (UNESPAR — Campus de Apucarana), integrando as entidades do `SistemaHotel` com uma API REST em Spring Boot.

## Requisitos

- Java 17 ou superior
- Maven 3.9+ Site: https://maven.apache.org/download.cgi

## Como executar

```bash
mvn spring-boot:run
```

A aplicação sobe em `http://localhost:8080`.

## Como executar os testes

```bash
mvn test
```

## Endpoints disponíveis

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `GET` | `/teste` | Verifica se a API está ativa |
| `GET` | `/quartos` | Lista todos os quartos |
| `GET` | `/quartos/{id}` | Busca um quarto pelo ID |
| `POST` | `/quartos` | Cadastra um novo quarto |
| `PUT` | `/quartos/{id}` | Atualiza os dados de um quarto |
| `DELETE` | `/quartos/{id}` | Remove um quarto |
| `GET` | `/quartos/tipo?tipo=DUPLO` | Filtra quartos por `Tipo` (`SIMPLES`, `DUPLO`, `SUITE`, `COBERTURA`, `SUPER_PREMIUM`) |
| `GET` | `/quartos/disponiveis` | Lista quartos com disponibilidade `DISPONIVEL` |
| `GET` | `/quartos/consulta` | Filtro combinado opcional (`tipo`, `valorMaximo`, `disponibilidade`) |
| `GET` | `/quartos/{id}/preco?dias=5&tipoTarifa=PROMOCIONAL` | Calcula o valor da estadia usando Strategy (`NORMAL` ou `PROMOCIONAL`) |
