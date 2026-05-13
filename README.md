# Pokemon REST API

A RESTful API built with Java and Spring Boot that allows you to manage a Pokemon database. This project was built to practice backend development concepts including REST APIs, CRUD operations, and database integration.

## Tech Stack

- Java 21
- Spring Boot 3.5
- Spring Data JPA
- PostgreSQL
- Maven

## Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /pokemons | Get all pokemons |
| GET | /pokemons/{id} | Get a pokemon by ID |
| POST | /pokemons | Create a new pokemon |
| PUT | /pokemons/{id} | Update a pokemon |
| DELETE | /pokemons/{id} | Delete a pokemon |

## How to Run

1. Make sure you have Java 21 and Docker installed
2. Start a PostgreSQL container:
```bash
docker run --name pokemon-db -e POSTGRES_PASSWORD=1234 -e POSTGRES_DB=pokemondb -p 5434:5432 -d postgres
```
3. Clone the repository and navigate to the project folder
4. Run the application:
```bash
.\mvnw spring-boot:run
```
5. The API will be available at `http://localhost:8080`

## Example Request

```json
POST /pokemons
{
    "nombre": "Charizard",
    "attackPoints": 15000,
    "defensePoints": 13000
}
```