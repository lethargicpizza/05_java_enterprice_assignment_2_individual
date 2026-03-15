# Personlig reflektion: Movie Review API

**Namn:** Per Nordenbrink
**Datum:** 2026-03-16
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
Problemet denna gången var att få till hela repot p g a strul med H2.

Kontext (när uppstod det, vad höll du på med):
När jag satt och trasslade med pom.xml och försökte starta upp projektet för första gången. Det gick inte att komma in på H2-databasen.
```

**Hur löste du det?**

```
Strulet med H2 berodde på avsaknad av giltig dependency, som varken fanns med i ursprunglig kod eller i kravspecen. Det här var ett problem som alla i klassen drabbades av så det diskuterades en del i klasschatten. Anna Andersson hittade däremot giltig dependency som hon gav till oss i klasschatten, det löste problemet för oss alla.
```

**Vad tar du med dig till nästa projekt?**

```
Lärdom:
Dubbelkolla alla dependencies och se alltid till att åtkomst till H2 fungerar helt och fullt innan man börjar koda.
```

---

### 2. REST API-design

**Välj en endpoint du är nöjd med och förklara designvalet.**

> T.ex. hur du hanterade felkoder, validering, DTO-struktur, eller relationen Movie/Review.

```
Endpoint:
MovieRequest är en av validatorerna som blev väldigt bra.

Varför du är nöjd med lösningen:
Det är fullt rimligt att sätta ett intervall på år, mellan 1888-2100 eftersom inga filmer fanns före 1888. Dock fick jag väldiga problem, då year är ett reserverat ord i SQL så det går inte att använda variabler med namn "year" i projektet. Dock tog det mig säkert ett par timmar innan jag kom underfund med hela problemet och lyckades lokalisera och åtgära problemet.
```

**Vad skulle du göra annorlunda om du startade om?**

```
Ärlig reflektion:
Man lär sig varje gång man gör fel. Med detta så ska man inte använda reserverade ord i SQL-språket när man jobbar med Java. Detta är dock lätt hänt om man inte känner till SQL-språket så bra och många kan säkert sitta flera timmar utan att förstå varför det blir fel.
```

---

### 3. Testning

**Vilket test var svårast att skriva och varför?**

> T.ex. ett `@DataJpaTest` med COALESCE, en `@WebMvcTest` med MockMvc, eller ett integrationtest med `@Sql`.

```
Svåraste testet:
Jag skulle inte säga att något test var "svårt" i betydelsen problematiskt, men averageRating_calculatedCorrectly() krävde mest tid att förstå och få rätt. Det handlade mer om analys än om att något var krångligt.

Varför det var svårt:
Testet gjorde att jag behövde förstå hur relationen mellan Movie och Review fungerar i praktiken och hur medelvärdet faktiskt beräknas. Även om koden var given behövde jag sätta mig in i hur datan flödar genom repository- och service-lagret för att kunna verifiera att logiken stämde.

Hur du löste det:
Jag lade in flera Review med olika ratings och kontrollräknade medelvärdet manuellt för att säkerställa att resultatet blev korrekt. Det gjorde det tydligt att logiken fungerade som avsett.
```

**Vilket test lärde dig mest om hur koden faktiskt fungerar?**

```
Test:
averageRating_calculatedCorrectly()

Vad du lärde dig:
Det handlar om att ha superkoll på relationen mellan de två tabellerna och säkerställa att det fungerar innan man ens försöker ge sig denna test (gäller i viss mån alla tester, men denna i synnerhet). Sen får man stoppa in flera Review med olika ratings och kontrollräkna att det blir rätt.
```

---

### 4. Reflektion på teststrategi

**Vad är skillnaden i vad `@DataJpaTest`, `@WebMvcTest` och `@SpringBootTest` testar?**

> Förklara med egna ord — inte kopierat från dokumentation.

```
@DataJpaTest testar:
Det är den databasnära koden och där är Repository (sök-metoder med sökning, filtrering och andra frågor) och entitetsklasserna representerade.

@WebMvcTest testar:
WebMvc (likt ASP.NET MVC i .NET) testar webbnära kod, såsom Controllers och Request. Även kod för validering finns med här.
Service-lagret finns däremot inte med här.

@SpringBootTest testar:
Hela webbapplikationen.
```

---

## Del 2: Fördjupad reflektion (frivillig)

### Valfri: Arkitektur

**Hur valde du att strukturera din `GlobalExceptionHandler`? Vilka HTTP-statuskoder returnerar du och varför?**

```
HttpStatus har fördefinierade konstanter, för vilka problem som har inträffat. MovieNotFound och ReviewNotFound triggas när man inte hittar önskat värde i databasen, då blir det NOT_FOUND som gäller.
Om man försöker anropa en ogiltig metod, så är anropet fel - så då använder man BAD_REQUEST.
Allmäna fel beror i regel på servern, så då gäller INTERNAL_SERVER_ERROR.
```

**Vad innebär `orphanRemoval = true` på `@OneToMany`-relationen? När gör det skillnad?**

```
Då tas posten verkligen bort på riktigt, utan den händer det ingenting alls.
```

### Valfri: Framtida förbättringar

**Om du hade 2 extra dagar, vad hade du lagt till?**

```
1. Se över search och kanske göra sökverktyget lite smartare, och undersöka vilka möjligheter det finns för att bygga ut sökverktyget (case insensitive, sökord som ingår i ord man letar efter). I så fall kunde API:t ha blivit mer användbart.
2. Stoppa in mer data i data.sql respektive test-data.sql
```

---

## Övrigt (frivilligt)

**Feedback på uppgiften eller kursen:**

```
Det var en uppgift som gick snabbt att genomföra, men inte för den sakens skull enkel. Hur mycket kod man än får på köpet så handlar det inte om en kopia utan det är databas och kod med helt egna namn. Det kräver att man förstår hur delarna hänger ihop så man kan justera koden därefter. Det gäller i synnerhet de delar som har med tester att göra.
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
