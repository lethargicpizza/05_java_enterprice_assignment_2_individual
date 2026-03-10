# Individuell uppgift 2: Movie Review API

**Typ:** Individuell uppgift
**Publiceras:** 2026-03-10
**Deadline:** 2026-03-17 - 08:00
**Betyg:** Godkänt (G) / Icke Godkänt (IG)

---

## Syfte

I grupuppgiften byggde ni ett REST API tillsammans. Nu ska du visa att du kan tillämpa samma mönster **på egen hand** — med en ny domän och med automatiserade tester som bevisar att koden fungerar.

Testerna är det som skiljer denna uppgift från grupuppgiften. Du kan använda Book Club API:et som strukturmall, men för att kunna skriva meningsfulla tester måste du förstå koden du skriver — ren copy-paste håller inte.

**Koppling till kursinnehåll:**

- **Kapitel 1–5:** Spring Boot, DI, IoC (projektets ryggrad)
- **Kapitel 6–10:** Spring Data JPA, `@OneToMany`, custom queries, transaktioner (datalagret)
- **Kapitel 11–15:** REST, `@RestController`, JSON, DTOs, `@ControllerAdvice` (API-lagret)
- **Kapitel 16:** Bean Validation (`@NotBlank`, `@Min`, `@Max`) (indata-validering)
- **Kapitel 17:** Testning med JUnit 5, Mockito, `@DataJpaTest`, `@WebMvcTest`, `@SpringBootTest`
- **Referens:** `book_club_api_demo_with_tests/`, du FÅR använda alla tekniker och mönster därifrån

---

## Uppgiftsbeskrivning

Du ska bygga ett REST API för en **filmrecensionstjänst**, en tjänst där filmer kan registreras och användare kan lämna recensioner med betyg.

Systemet har två resurser med en tydlig relation:

```
Movie (id, title, director, genre, releaseYear, description)
  └── @OneToMany(cascade = ALL, orphanRemoval = true)
         ↓
Review (id, rating 1–5, comment, reviewer, createdAt)
  └── @ManyToOne → Movie
```

### Domän

**Du MÅSTE använda domänen Movie Review (Movie + Review).** Du får INTE välja en annan domän.

---

## Krav

### Del 1: Entiteter och databaslager

**Du ska:**

1. Skapa entiteterna `Movie` och `Review` med korrekt JPA-mappning
2. Använda H2 in-memory databas (ingen extern databas krävs)
3. Förse databasen med testdata via `data.sql` (minst 3 filmer, minst 2 recensioner per film)

<details>
<summary><strong>Checklista</strong></summary>

- [ ] `Movie`-entitet med fälten: `id`, `title`, `director`, `genre`, `releaseYear`, `description`
- [ ] `Review`-entitet med fälten: `id`, `rating` (1–5), `comment`, `reviewer`, `createdAt`
- [ ] `@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)` på `Movie`
- [ ] `@ManyToOne` på `Review` med `@JoinColumn`
- [ ] `@JsonManagedReference` / `@JsonBackReference` (eller `@JsonIgnore`) för att förhindra oändlig rekursion
- [ ] H2 konfigurerat i `application.properties`
- [ ] `data.sql` med minst 3 filmer och totalt minst 6 recensioner (minst 2 per film)
- [ ] Minst 1 custom query i repository (t.ex. `findByGenre`, `findByDirectorContainingIgnoreCase`)

</details>

---

### Del 2: Servicelager

**Du ska:**

1. Samla all affärslogik i `@Service`-klasser
2. Controllrar FÅR INTE innehålla affärslogik, de anropar bara service

<details>
<summary><strong>Checklista</strong></summary>

- [ ] `MovieService` med metoder för CRUD + sökning
- [ ] `ReviewService` med metoder för CRUD per film
- [ ] Constructor injection används ÖVERALLT (ingen `@Autowired` på fält)
- [ ] `@Transactional` på metoder som ändrar data

</details>

---

### Del 3: DTOs

Entiteter FÅR ALDRIG skickas direkt till klienten. Du måste använda DTOs.

**Du ska skapa:**

| Klass             | Syfte                         |
|-------------------|-------------------------------|
| `MovieRequest`    | Indata vid POST/PUT av film   |
| `MovieResponse`   | Utdata vid GET av film        |
| `ReviewRequest`   | Indata vid POST av recension  |
| `ReviewResponse`  | Utdata vid GET av recension   |

<details>
<summary><strong>Checklista</strong></summary>

- [ ] `MovieRequest`, validerad indata (se Del 5 för annotationer)
- [ ] `MovieResponse`, innehåller inte JPA-entitet direkt, inkluderar en lista av `ReviewResponse` (vid `GET /movies/{id}`)
- [ ] `ReviewRequest`, validerad indata
- [ ] `ReviewResponse`, innehåller `movieId` (inte hela Movie-objektet)
- [ ] Entitetsobjekt (`Movie`, `Review`) finns INTE i någon controller- eller service-returtyp som exponeras externt

</details>

---

### Del 4: REST API-endpoints

#### Movie-endpoints (`MovieController`)

| Metod    | Endpoint          | Beskrivning                                              | Statuskod |
|----------|-------------------|----------------------------------------------------------|-----------|
| `GET`    | `/movies`         | Hämta alla filmer (med paginering)                       | 200       |
| `GET`    | `/movies/{id}`    | Hämta en film (inkl. recensioner)                        | 200 / 404 |
| `POST`   | `/movies`         | Skapa ny film                                            | 201       |
| `PUT`    | `/movies/{id}`    | Uppdatera film                                           | 200 / 404 |
| `DELETE` | `/movies/{id}`    | Ta bort film (+ alla recensioner via cascade)            | 204 / 404 |
| `GET`    | `/movies/search`  | Sök filmer: stödjer `?genre=action` OCH `?director=Nolan` | 200       |

#### Review-endpoints (`ReviewController`)

| Metod    | Endpoint                      | Beskrivning                          | Statuskod |
|----------|-------------------------------|--------------------------------------|-----------|
| `POST`   | `/movies/{movieId}/reviews`   | Lägg till recension på en film       | 201 / 404 |
| `GET`    | `/movies/{movieId}/reviews`   | Hämta alla recensioner för en film   | 200 / 404 |
| `DELETE` | `/reviews/{reviewId}`         | Ta bort en recension                 | 204 / 404 |

#### Extra endpoints (båda krävs)

- `GET /movies/{id}/average-rating`, returnerar snittbetyg som ett tal (t.ex. `{ "averageRating": 3.7 }`)
- `GET /movies/top-rated?minRating=4`, filmer med snittbetyg ≥ minRating

<details>
<summary><strong>Checklista</strong></summary>

- [ ] Alla Movie-endpoints implementerade med korrekt HTTP-verb och statuskod
- [ ] Alla Review-endpoints implementerade
- [ ] `GET /movies/{id}/average-rating` implementerad och fungerande
- [ ] `GET /movies/top-rated?minRating=4` implementerad och fungerande
- [ ] `ResponseEntity<T>` används för att kontrollera statuskoder

</details>

#### Paginering (G-krav)

`GET /movies` MÅSTE stödja paginering via Spring Datas `Pageable`:

```
GET /movies?page=0&size=10
GET /movies?page=1&size=5&sort=title,asc
```

<details>
<summary><strong>Checklista</strong></summary>

- [ ] `GET /movies` accepterar `page`, `size`, `sort`-parametrar
- [ ] Returnerar `Page<MovieResponse>`

</details>

---

### Del 5: Validering

Alla indata-DTOs MÅSTE valideras med Bean Validation.

**`MovieRequest`, obligatoriska annotationer:**

```java
@NotBlank String title
@NotBlank String director
@NotBlank String genre
@Min(1888) @Max(2100) int releaseYear   // 1888 = första filmen i historien
// description är valfri (ingen annotation krävs)
```

**`ReviewRequest`, obligatoriska annotationer:**

```java
@Min(1) @Max(5) int rating
@NotBlank @Size(min = 3, max = 1000) String comment
@NotBlank String reviewer
```

<details>
<summary><strong>Checklista</strong></summary>

- [ ] `@Valid` används i controller-parametrar (`@RequestBody @Valid MovieRequest request`)
- [ ] Valideringsfel returnerar HTTP 400 med ett läsbart felmeddelande
- [ ] Felsvar innehåller `status`, `message`, `timestamp` (se Del 6)

</details>

---

### Del 6: Felhantering

Du ska ha en global `@ControllerAdvice` som hanterar fel konsekvent.

**`GlobalExceptionHandler` MÅSTE hantera:**

| Undantag                          | HTTP-svar                    |
|-----------------------------------|------------------------------|
| `MovieNotFoundException`          | 404 Not Found                |
| `ReviewNotFoundException`         | 404 Not Found                |
| `MethodArgumentNotValidException` | 400 Bad Request (validering) |
| `Exception` (catch-all)           | 500 Internal Server Error    |

**Standardiserat felsvar:**

```json
{
  "status": 404,
  "message": "Movie with id 99 was not found",
  "timestamp": "2026-03-10T10:15:30"
}
```

<details>
<summary><strong>Checklista</strong></summary>

- [ ] `MovieNotFoundException` och `ReviewNotFoundException` definierade som egna klasser
- [ ] `GlobalExceptionHandler` med `@ControllerAdvice` hanterar minst de 3 fallen ovan
- [ ] Alla felsvar innehåller `status`, `message`, `timestamp`
- [ ] 404 visas när film/recension inte hittas (INTE 500)

</details>

---

### Del 7: Logging

Du ska logga viktiga händelser i applikationen.

**Minimikrav:**

```java
private static final Logger log = LoggerFactory.getLogger(MovieService.class);
```

**Du MÅSTE logga (minst):**

- `INFO`: när en film skapas: `"Created movie: {title} (id={id})"`
- `INFO`: när en recension skapas: `"Added review to movie id={movieId}, rating={rating}"`
- `INFO`: när en film tas bort: `"Deleted movie id={id}"`
- `WARN`: när en film/recension inte hittas: `"Movie with id={id} not found"`
- `ERROR`: i catch-all exception handler: `"Unexpected error: {message}"`

<details>
<summary><strong>Checklista</strong></summary>

- [ ] SLF4J används (`LoggerFactory.getLogger(...)`)
- [ ] Ingen `System.out.println` för applikationsloggning
- [ ] Minst create, delete och felhantering loggas
- [ ] Loggmeddelanden är informativa (innehåller id eller titel)

</details>

---

### Del 8: Swagger

<details>
<summary><strong>Checklista</strong></summary>

- [ ] SpringDoc OpenAPI konfigurerat i `pom.xml` (`springdoc-openapi-starter-webmvc-ui`)
- [ ] `GET http://localhost:8080/swagger-ui.html` öppnas i webbläsaren utan fel
- [ ] Alla endpoints syns i Swagger UI

</details>

---

### Del 9: Tester

Detta är det centrala tillägget jämfört med grupuppgiften. Du ska skriva minst **15 automatiserade tester** fördelade på minst **4 testtyper**.

**Teknisk konfiguration (viktigt):**

- Spring Boot 4.0.3 använder `@MockitoBean` — **INTE** `@MockBean` (som är borttaget i 4.x)
- H2 in-memory databas används automatiskt i tester (ingen extern databas krävs)
- Kör alla tester med: `mvn test`

#### Testtyp 1: Repository-tester — minst 3 tester

Annoteras med `@DataJpaTest`. Använder `TestEntityManager` för att sätta upp testdata.

**Du MÅSTE ha tester för:**

- `findByGenre` (eller motsvarande sökmetod) returnerar rätt filmer
- `findByDirectorContainingIgnoreCase` (case-insensitive sökning fungerar)
- `findAverageRatingByMovieId` returnerar `0.0` (inte `null`) för film utan recensioner — kräver `COALESCE` i JPQL-query

<details>
<summary><strong>Checklista</strong></summary>

- [ ] Minst 3 `@DataJpaTest`-tester
- [ ] `TestEntityManager` används för att populera testdata
- [ ] `findByGenre` testad
- [ ] `findByDirectorContainingIgnoreCase` testad (case-insensitive)
- [ ] `findAverageRatingByMovieId` testad för film utan recensioner (förväntat: 0.0)

</details>

#### Testtyp 2: Service unit-tester — minst 5 tester

Annoteras med `@ExtendWith(MockitoExtension.class)`. Använder `@Mock` och `@InjectMocks` — inga Spring-kontext behövs.

**Du MÅSTE ha tester för:**

- `findById` → returnerar `MovieResponse` när film finns
- `findById` → kastar `MovieNotFoundException` när film saknas (använd `assertThrows`)
- `create` → sparar och returnerar en ny film
- `delete` → anropar `repository.deleteById` exakt en gång
- `delete` → kastar `MovieNotFoundException` när film saknas

<details>
<summary><strong>Checklista</strong></summary>

- [ ] Minst 5 service unit-tester med `@ExtendWith(MockitoExtension.class)`
- [ ] `@Mock MovieRepository` och `@InjectMocks MovieService` (eller `ReviewService`)
- [ ] `findById` testad för happy path (returnerar MovieResponse)
- [ ] `findById` testad för exception (assertThrows)
- [ ] `create` testad (verifierar att repository.save anropas)
- [ ] `delete` testad för happy path (verifierar deleteById)
- [ ] `delete` testad för exception (assertThrows)

</details>

#### Testtyp 3: Controller-tester — minst 4 tester

Annoteras med `@WebMvcTest(MovieController.class)`. Använder `MockMvc` och `@MockitoBean` för service-beroenden.

**Du MÅSTE ha tester för:**

- `GET /movies` → 200 OK och JSON-lista i svaret
- `POST /movies` med giltig body → 201 Created
- `POST /movies` med blank `title` → 400 Bad Request (valideringsfel)
- `GET /movies/{id}` med okänt id → 404 Not Found

<details>
<summary><strong>Checklista</strong></summary>

- [ ] Minst 4 `@WebMvcTest`-tester
- [ ] `@MockitoBean` används (INTE `@MockBean`)
- [ ] `GET /movies` → 200 OK testad
- [ ] `POST /movies` med giltig body → 201 testad
- [ ] `POST /movies` med blank title → 400 testad
- [ ] `GET /movies/{id}` med okänt id → 404 testad

</details>

#### Testtyp 4: Integrationstester — minst 3 tester

Annoteras med `@SpringBootTest` och `@AutoConfigureMockMvc`. Startar hela Spring-kontexten mot H2.

**Du MÅSTE ha tester för:**

- Skapa en film med POST → GET på samma film returnerar 200 med korrekt data
- DELETE film → efterföljande GET returnerar 404
- `GET /movies/{id}/average-rating` efter att recensioner lagts till returnerar korrekt snitt

<details>
<summary><strong>Checklista</strong></summary>

- [ ] Minst 3 `@SpringBootTest`-tester
- [ ] `@AutoConfigureMockMvc` och `@ActiveProfiles("test")` används
- [ ] POST → GET-flöde testat (round-trip)
- [ ] DELETE → 404-flöde testat
- [ ] average-rating beräkning testad mot verklig databas

</details>

#### Sammanfattning testkrav

| Testtyp | Annotation | Minst |
|---------|-----------|-------|
| Repository | `@DataJpaTest` | 3 tester |
| Service unit | `@ExtendWith(MockitoExtension.class)` | 5 tester |
| Controller | `@WebMvcTest` + `@MockitoBean` | 4 tester |
| Integration | `@SpringBootTest` | 3 tester |
| **Totalt** | | **minst 15 tester** |

> **VIKTIGT:** `mvn test` måste köras utan fel. Tester som inte kompilerar räknas inte.

---

### Del 10: Testfil (`generated-requests.http`)

Du MÅSTE leverera en IntelliJ HTTP Client-fil som täcker **alla** endpoints.

**Fil:** `generated-requests.http` (i projektets rot, bredvid `pom.xml`)

<details>
<summary><strong>Filen MÅSTE innehålla anrop till</strong></summary>

- [ ] `GET /movies` (med `?page=0&size=10`)
- [ ] `GET /movies/{id}` (med ett id som finns i `data.sql`)
- [ ] `POST /movies` (med giltig JSON-body)
- [ ] `PUT /movies/{id}`
- [ ] `DELETE /movies/{id}`
- [ ] `GET /movies/search?genre=...` och `GET /movies/search?director=...`
- [ ] `POST /movies/{movieId}/reviews`
- [ ] `GET /movies/{movieId}/reviews`
- [ ] `DELETE /reviews/{reviewId}`
- [ ] `GET /movies/{id}/average-rating`
- [ ] `GET /movies/top-rated?minRating=4`
- [ ] Minst 1 anrop som testar felhantering (t.ex. GET på icke-existerande id)

</details>

**Format:**

```http
### Hämta alla filmer (sida 1, 10 per sida)
GET http://localhost:8080/movies?page=0&size=10
Accept: application/json

###

### Skapa ny film
POST http://localhost:8080/movies
Content-Type: application/json

{
  "title": "Inception",
  "director": "Christopher Nolan",
  "genre": "Sci-Fi",
  "releaseYear": 2010,
  "description": "A thief who steals corporate secrets through dream-sharing technology"
}
```

> **VIKTIGT:** Filen ska fungera utan att du manuellt behöver redigera URL:er eller id:n, förutsatt att `data.sql` är laddad.

---

### Del 11: Projektstruktur

**Du MÅSTE följa denna paket- och filstruktur:**

```
movie-review-api/
├── pom.xml
├── generated-requests.http
├── README.md
└── src/
    ├── main/
    │   ├── java/se/edugrade/java25/enterprise/moviereview/
    │   │   ├── MovieReviewApiApplication.java
    │   │   ├── controller/
    │   │   │   ├── MovieController.java
    │   │   │   └── ReviewController.java
    │   │   ├── service/
    │   │   │   ├── MovieService.java
    │   │   │   └── ReviewService.java
    │   │   ├── repository/
    │   │   │   ├── MovieRepository.java
    │   │   │   └── ReviewRepository.java
    │   │   ├── model/
    │   │   │   ├── Movie.java
    │   │   │   └── Review.java
    │   │   ├── dto/
    │   │   │   ├── MovieRequest.java
    │   │   │   ├── MovieResponse.java
    │   │   │   ├── ReviewRequest.java
    │   │   │   └── ReviewResponse.java
    │   │   └── exception/
    │   │       ├── GlobalExceptionHandler.java
    │   │       ├── MovieNotFoundException.java
    │   │       └── ReviewNotFoundException.java
    │   └── resources/
    │       ├── application.properties
    │       └── data.sql
    └── test/
        └── java/se/edugrade/java25/enterprise/moviereview/
            ├── repository/
            │   └── MovieRepositoryTest.java
            ├── service/
            │   └── MovieServiceTest.java
            ├── controller/
            │   └── MovieControllerTest.java
            └── integration/
                └── MovieReviewIntegrationTest.java
```

> **VIKTIGT:** Avvik från paketstrukturen `se.edugrade.java25.enterprise.moviereview` accepteras INTE.

---

### Del 12: Git och dokumentation

Forka repot som vanligt.

---

## Inlämning

Ladda upp en tom fil som heter `klar.md` på Learnpoint. Bifoga GitHub-länken i kommentarsfältet. Läraren rättar direkt i ditt repo.

---

## Bedömning

G kräver att ALLA kritiska krav är uppfyllda (de markerade ⭐ i lärarrubricen), samt att du uppfyller minst 80% av totalpoängen. I praktiken innebär det att alla obligatoriska delar (Del 1–12) är genomförda:

- `mvn test` körs utan fel
- Minst 15 tester fördelade på alla 4 testtyper (Repository, Service, Controller, Integration)
- Alla specificerade tester per testtyp finns (se Del 9)

> Det finns inga VG-krav för denna uppgift.

---

## Resurser

### Kursens läromedel

- Kapitel 1–5: Spring Boot & DI
- Kapitel 6–10: Spring Data JPA
- Kapitel 11–15: REST, DTOs, Exception Handling
- Kapitel 16: Bean Validation
- Kapitel 17: Testning med Spring Boot

### Referensprojekt

- `book_club_api_demo_with_tests/` — komplett exempelprojekt med 63 tester du FÅR använda som mall

### Dokumentation

- Spring Data JPA: <https://spring.io/projects/spring-data-jpa>
- Spring Web: <https://docs.spring.io/spring-framework/reference/web/webmvc.html>
- Bean Validation: <https://hibernate.validator.org/documentation/>
- SpringDoc OpenAPI: <https://springdoc.org/>
- Spring Boot Testing: <https://docs.spring.io/spring-boot/reference/testing/>
- Mockito: <https://site.mockito.org/>

---

<details>
<summary><strong>Tidplan och milstolpar</strong></summary>

### Dag 1

- GitHub-repo skapat
- Projekt genererat från Spring Initializr med `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, H2, SpringDoc, Lombok
- `Movie`- och `Review`-entiteter klara med `@OneToMany`/`@ManyToOne`
- `data.sql` med testdata

**Checkpoint dag 1:** Entiteter + pom.xml incheckade, applikationen startar.

### Dag 2–3

- DTOs, repositories, service-klasser klara
- CRUD för Movie implementerat och testat via Swagger eller HTTP-klient
- CRUD för Review implementerat
- Repository-tester och service unit-tester skrivna (`@DataJpaTest`, `@ExtendWith(MockitoExtension.class)`)

**Checkpoint dag 3:** Minst 8 tester klara och gröna.

### Dag 4

- Validering, felhantering och logging implementerade
- Båda extra endpoints (average-rating och top-rated) implementerade
- Controller-tester och integrationstester skrivna
- `generated-requests.http` komplett

**Checkpoint dag 4:** `mvn test` ger minst 15 gröna tester.

### Dag 5

- README klar och komplett (kör-instruktioner + endpoint-översikt + testinstruktioner)
- Sista genomgång: alla G-krav checkade av
- Klar.md laddad upp på Learnpoint med GitHub-länk

</details>

---

**Frågor?** Ta upp dem på handledning eller kontakta läraren via Teams.

---

**Lycka till!**
