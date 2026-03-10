# Personlig reflektion: Movie Review API

**Namn:** _____________________
**Datum:** _____________________
**Kurs:** Enterprise Java (05)

---

> **Konfidentiellt:** Lämna INTE in i GitHub. Lämna in separat via Learnpoint.
>
> **Tips:** Korta, ärliga, konkreta svar är bättre än långa vaga generaliseringar. Ge specifika exempel från koden.

**Tid:** 15–20 minuter

---

## Del 1: Grundläggande reflektion (obligatorisk för G)

### 1. Tekniska val

**Vilket tekniskt problem stötte du på under projektet?**

> Beskriv: Vad var problemet? När uppstod det? Vad fick du för felmeddelande?

```
Problem:


Kontext (när uppstod det, vad höll du på med):
```

**Hur löste du det?**

```
Lösning steg för steg:
```

**Vad tar du med dig till nästa projekt?**

```
Lärdom:
```

---

### 2. REST API-design

**Välj en endpoint du är nöjd med och förklara designvalet.**

> T.ex. hur du hanterade felkoder, validering, DTO-struktur, eller relationen Movie/Review.

```
Endpoint:


Varför du är nöjd med lösningen:
```

**Vad skulle du göra annorlunda om du startade om?**

```
Ärlig reflektion:
```

---

### 3. Testning

**Vilket test var svårast att skriva och varför?**

> T.ex. ett `@DataJpaTest` med COALESCE, en `@WebMvcTest` med MockMvc, eller ett integrationtest med `@Sql`.

```
Svåraste testet:


Varför det var svårt:


Hur du löste det:
```

**Vilket test lärde dig mest om hur koden faktiskt fungerar?**

```
Test:


Vad du lärde dig:
```

---

### 4. Reflektion på teststrategi

**Vad är skillnaden i vad `@DataJpaTest`, `@WebMvcTest` och `@SpringBootTest` testar?**

> Förklara med egna ord — inte kopierat från dokumentation.

```
@DataJpaTest testar:


@WebMvcTest testar:


@SpringBootTest testar:
```

---

## Del 2: Fördjupad reflektion (frivillig)

### Valfri: Arkitektur

**Hur valde du att strukturera din `GlobalExceptionHandler`? Vilka HTTP-statuskoder returnerar du och varför?**

```
[Frivilligt svar]
```

**Vad innebär `orphanRemoval = true` på `@OneToMany`-relationen? När gör det skillnad?**

```
[Frivilligt svar]
```

### Valfri: Framtida förbättringar

**Om du hade 2 extra dagar, vad hade du lagt till?**

```
1.

2.

3.
```

---

## Övrigt (frivilligt)

**Feedback på uppgiften eller kursen:**

```
[Skriv fritt]
```

---

## Bedömning

**Godkänt (G) kräver att alla fyra delar i Del 1 är besvarade med:**
- Konkreta exempel från din kod (inte vaga generaliseringar)
- Ärlig reflektion om vad som var svårt

**Godkänt svar:**
> "Mitt svåraste test var `findAverageRatingByMovieId_noReviews_returnsZero` i `@DataJpaTest`. COALESCE returnerar `null` i JPQL om inga reviews finns — men min metod deklarerade returtypen som `double`, vilket kastade `NullPointerException`. Jag löste det genom att ändra returtyp till `Double` (wrapper) och hantera `null` i service-lagret."

**Inte godkänt svar:**
> "Testningen var lite svår men jag löste det. Jag lärde mig mycket om Spring Boot."
> (För vagt — inga konkreta exempel)

---

## Inlämning

- **Filnamn:** `personal_reflection_[DITTNAMN].pdf` eller `.md`
- **Plattform:** Learnpoint (INTE GitHub)
- **Deadline:** Samma som uppgiften, kl. 08:00

> **VIKTIGT:** Utan personlig reflektion → IG på hela uppgiften, även om koden är korrekt.
