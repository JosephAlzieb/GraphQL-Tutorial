# GraphQL Tutorial – Spring Boot

Dieses Projekt zeigt eine einfache **GraphQL API mit Spring Boot**.  
Es verwaltet **Books**, **Articles** und **Authors** – aktuell mit **In-Memory-Repositories** (Listen statt Datenbank).

## Features
- **Queries**
    - `books`, `bookById`
    - `articles`, `articleById`
    - `authors`, `authorById`
    - `booksByAuthor`
    - `articlesByAuthor`
    - `authorsByCountry`
- **Mutations**
    - `addBook`
    - `addArticle`
    - `addAuthor`

## Architektur
- **Model**: Entities (`Book`, `Article`, `Author`, `Country`)
- **Repository**: In-Memory-Datenhaltung
- **Service**: Business-Logik
- **Controller (Resolver)**: GraphQL Endpunkte
- **Schema**: in `src/main/resources/graphql/*.graphqls`

## Starten
```bash
mvn spring-boot:run
```
## Testen
- GraphiQL: `http://localhost:8080/graphiql`
- Postman: GraphQL Anfrage an `http://localhost:8080/graphql`
- cURL:
```bash
curl -X POST -H "Content-Type: application/json" --data '{ "query": "{ books { id title author { name } } }" }' http://localhost:8080/graphql
``` 
## Beispielanfragen
### Query: Alle Bücher
```graphql
{
  books {
    id
    name
    author {
      id
      name
      country {
        id
        name
      }
    }
  }
}
```
### Query: Buch nach ID
```graphql
{
  bookById(id: "b1") {
    id
    name
    author {
      id
      name
      country {
        id
        name
      }
    }
  }
}
```
### Query: Autoren nach Land
```graphql
{
  authorsByCountry(countryName: "c1") {
    id
    name
    country {
      id
      name
    }
  }
}
```
### Mutation: Neues Buch hinzufügen
```graphql
mutation {
  addBook(input: { id: "b7", name: "GraphQL mit Spring Boot", authorId: "a1" }) {
    id
    name
    author {
      id
      name
    }
  }
}
```

## Abhängigkeiten
- Spring Boot Starter Web
- Spring Boot Starter GraphQL
