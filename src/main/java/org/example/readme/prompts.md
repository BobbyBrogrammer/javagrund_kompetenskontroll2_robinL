## Prompts LLM

#### Prompt till AI:

* Skriv startkoden för en rekryteringsapplikation i Java som kan hantera kandidater med 
namn, ålder, bransch och erfarenhet.

_Prompten baserades på bakgrundsbeskrivningen till uppgiften. Den genererade en grund med klasserna 
Candidate och CandidateRepository, grundläggande filter samt en enkel meny._

Vilket gav mig en snabb start och en tydlig bild hur jag kunde strukturera upp projektet, men koden
saknade tydlig separering av ansvar.
Menyn hanterade både inmatning, logik och utskrift, vilket bryter mot **Single Responsibility Principle (SRP)**.

#### Prompt till AI:
* Hur ska jag gå till väga för att flytta ut varje menyval till egna metoder och följa SRP i menyn?

Jag hade redan förstått att menyn behövde delas upp, men använde prompten för att få vägledning kring
hur jag kunde strukturera upp den enligt **Single Responsibility Principle (SRP)**. 
AI:n visade exempel på hur varje menyval kunde flyttas till metoder eller till en separat klass,
och det var precis så jag själv hade tänkt, att skapa en separat klass för att hantera menyvalen.

På så sätt fick Menu endast ansvar för navigering och MenuMethods hanterar funktionaliteten.
Genom att jag jämför mina egna ideér med AI:s förslag får jag både bekräftelse och nya insikter.

#### Prompt till AI:
* Jag använder en Scanner i både menu och MenuMethods. Hur kan jag refaktorera så att endast **InputHandler**
ansvarar för användarinmatning enligt SOLID?

AI:n föreslog att flytta all Scanner-hantering till **InputHandler** och låta **MenuMethods** anropa 
read-metoder därifrån.
Vilket gav tydlig ansvarsfördelning, förbättrad testbarhet och bättre struktur.
Men senare in i kodningen så var jag inte helt nöjd och ansåg att **InputHandler** har hand om mer saker
än den borde enligt **Single Responsibility Principle (SRP)**. 

#### Vilket ledde mig till nästa prompt ->

* Hur kan jag ersätta Scanner med ett gränssnitt för in och utmatning enligt DIP, så att min InputHandler
inte beror på System.in?

AI:n föreslog att skapa ett gränssnitt(IO) med metoder för readLine() och printLine(), och låta 
**InputHandler** och **OutputHandler** arbeta mot det gränssnittet. Vilket gjorde programmet mer 
flexibelt, testbart, i linje med **Dependency Inversin Principle (DIP)**, och snyggare!

#### Prompt till AI:
* Hur kan jag skapa tester för CandidateService med Mockito och JUnit på ett professsionellt sätt?

Jag hade redan en grundläggande förståelse för hur JUnit och Mockning fungerar, men jag ville se hur jag
kunde testa logiken i **CandidateService** mer professionellt.
AI:n visade exempel på hur jag kan använda **ArgumentCaptor** för att kontrollera vilket objekt som 
skickades vidare till repositoryts add-metod.

Jag förstod värdet av att använda **ArgumentCaptor** eftersom det gav mig möjlighet att granska det exakta
objektet som skickas vidare i metoden. Det gav mig djupare förståelse för hur man kan testa _beteende_ 
istället för bara _resultat_.

Jag skapade även fler tester för olika scenarier, som filtrering efter bransch, erfarenhet och alfabetisk
sortering. Vilket bekräftade att min logik inuti **CandidateService** fungerade som den skulle.


### Sammanfattning av LLM:
Min erfarenhet kring användning av LLM är att den börjar med väldigt grundläggande svar i början,
men blir allt mer relevant och användbar ju tydligare och mer specifikt man formulerar sina prompts.
Ju mer jag konverserade med den desto mer märkte jag att den anpassar sig till min kodstil och vad jag 
vill uppnå. 
AI är ett suveränt verktyg men det går inte att bara förlita sig helt på den, utan det måste finnas en 
människa bakom som faktiskt tänker, testar och förstår helheten i programmet.

### Jämförelse och reflektion över prompts:
När jag jämförde min olika prompts märkte jag tydligt hur kvaliteten på svaren förbättrades ju mer
specifik jag blev i mina formuleringar.

Den första prompten, där jag bad om en grundläggande rekryteringsapplikation gav ett bra startförslag
men utan tydlig struktur enligt SOLID.

När jag senare formulerade mig bättre och mer specifika frågor, som hur jag kunde flytta ut menyval
till egna metoder, eller hur jag kunde ersätta Scanner med ett gränssnitt, blev svaren både mer
relevanta och praktiskt användbara.

Jag har lärt mig att AI:n fungerar bäst när man själv har en tydlig tanke/idé och kan styra den mot
ett specifikt mål. 
Ju mer kontext och detaljer jag gav, desto mer kvalitativa och realistiska blev
svaren. Det gjorde också att jag kunde utveckla min egna förståelse, snarare än att bara följa
instruktioner.