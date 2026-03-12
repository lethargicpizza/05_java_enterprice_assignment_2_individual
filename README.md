# Projekt - Movie Review API

REST-API för att hantera filmer och recensioner.

## Förutsättningar

- Java Development Kit (Amazon Corretto) 21 LTS
- Maven (för att bygga och köra projektet)
- SpringBoot
- Lägg till loggning med `SLF4J` och `Logback`

## Instruktioner

1. Projektet är byggt som ett **Maven-projekt**. Alla beroenden installeras automatiskt via `pom.xml`.
2. Applikation använder H2-databas. Ingen extern databasserver krävs.
3. Klona repot och öppna projektet i IntelliJ IDEA. 
4. Starta applitkationen genom att köra Main.java. Applikationen startar i konsolmenyn. 
5. Välj ett alternativ från menyn för att köra applikationen vidare. 

## H2 Console

- URL: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:_5_java_enterprice_assignment_2_individual
- User: sa
- Password: sa


## Swagger (om du har)

 - http://localhost:8080/swagger-ui.html

## API-översikt

### Movies

| Metod | Endpoint | Beskrivning |
|-------|----------|-------------|
| GET | `/movies` | Hämta alla film |
| GET | `/movies/{id}` | Hämta en film via ID |
| POST | `/movies` | Skapa en ny film |
| PUT | `/movies/{id}` | Uppdatera en film |
| DELETE | `/movies/{id}` | Ta bort en film |
| GET | `/movies/search` | Tar fram filmer utifrån regissör och genre |
| POST | `/movies/{id}/reviews` | Skriver en ny recension |
| GET | `/movies/{id}/reviews` | Hämtar alla recensioner för en film |
| GET | `/movies/top-rated` | Visar top x recensioner (du anger x själv) |
| GET | `/movies/{id}/average-rating` | Hämtar ett snitt-betyg för en film |

### Reviews

| Metod | Endpoint | Beskrivning |
|-------|----------|-------------|
| GET | `/movies/{id}/reviews` | Hämta alla recensioner för en specifik film |
| POST | `/movies/{id}/reviews` | Skapa en recension för en film |
| DELETE | `/reviews/{id}` | Ta bort en recension |
