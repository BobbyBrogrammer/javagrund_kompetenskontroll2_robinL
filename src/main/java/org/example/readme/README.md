## Motivering av 2 klasser och SOLID-principer

### InputHandler - Single Responsibility & Dependency Inversion

**InputHandler** har ett enda syfte: att hantera och validera användarens inmatning.
Från början i projektet låg både inmatning och logik utspritt i menyn, men genom att införa **InputHandler** fick
programmet ett tydligt separationsansvar enligt **Single Responsibility Principle (SRP)**.

Nu ansvarar klassen enbart för inläsning och validering, medan **Menu** fokuserar på navigering och 
**CandidateService** på affärslogik.

I ett senare skede byttes den direkta "Scanner användningen" ut mot ett gränssnitt (IIO), vilket följer 
**Dependency Inversion Principle (DIP)**.
Det innebär att **InputHandler** inte längre är beroende av en konkret inmatningskälla, utan arbetar mot ett abstrakt
gränssnitt. Vilket gör det möjligt att byta till exempelvis en filinmatning, utan att ändra någon kod i klassen.


### **CandidateService - Open/Closed & Single Responsibility**

**CandidateService** har ett enda syfte: att hantera logiken kring kandidater, såsom att lägga till, ta bort, filtrera
och sortera. 
Tidigare i projektet fanns delar av logiken utspritt i andra klasser, men genom att samla den här
skapades en tydlig separation av ansvar enligt **Single Responsibility Principle (SRP)**.

Klassen fokuserar endast på verksamhetslogik den sorterar och returnerar kandidater, men själva utskriften hanteras
av **OutputHandler**. På så sätt hålls affärslogik och presentation helt isär.

**CandidateService** följer också **Open/Closed Principle (OCP)**. 
Nya filter kan enkelt läggas till genom nya implementationer av CandidateFilter gränssnittet, utan att behöva 
ändra befintlig kod i **CandidateService**.
Det gör klassen lätt att underhålla och väl föreberedd inför framtida utökningar när fler filtreringssätt 
behövs.