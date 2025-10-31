package org.example.Outputs;
import org.example.Domain.Candidate;
import org.example.systemIO.IIO;
import java.util.List;
import java.util.Map;
//Den här klassens ansvar är att hantera all utskrift till användaren.
//Den följer (SRP) genom att endast fokusera på presentation, inte logik.
//Den arbetar mot IIO gränssnittet för att följa (DIP) vilket gör att utskriften enkelt kan bytas ut mot t.ex en
//textfil utan att påverka befintlig kod.
public class OutputHandler {
    private final IIO io;
    public OutputHandler(IIO io) {
        this.io = io;
    }
    //--------------------------Lägg till / ta bort kandidat--------------------------------------
    public void printCandidateAdded(String name) {
        io.printLine("Kandidaten " + name + " har lagts till!");
    }
    public void printRemovedCandidateSuccess(String name) {
        io.printLine("Kandidaten " + name + " togs bort.");
    }
    public void printRemoveCandidateFail(String name) {
        io.printLine("Det finns ingen kandidat med namnet " + name + " att ta bort.");
    }
    //--------------------------------------------------------------------------------------------
    //-------------------------------ShowAllCandidates--------------------------------------------
    public void printShowAllCandidatesSuccess(List<Candidate> candidates) {
        io.printLine("\n--- Alla registrerade kandidater ---");
        candidates.forEach(c -> io.printLine(c.toString()));
    }
    public void printShowAllCandidatesFail() {
        io.printLine("Det finns inga registrerade kandidater ännu.");
    }
    //---------------------------------------------------------------------------------------------
    //-------------------------------filterCandidates----------------------------------------------
    public void printFilterMenu() {
        io.printLine("\n\uD83D\uDD0EFiltrera kandidater\uD83D\uDD0D");
        io.printLine("1. Efter bransch");
        io.printLine("2. Efter antal års yrkeserfarenhet");
        io.printLine("3. Efter bransch och minst antal års yrkeserfarenhet");
    }
    public void printInvalidFilterMenuChoice() {
        io.printLine("Ogiltigt filtermenyval.");
    }
    public void printFilterResultSuccess(List<Candidate> result) {
        io.printLine("\n--- Filterresultat ---");
        result.forEach(c -> io.printLine(c.toString()));
    }
    public void printFilterResultFail() {
        io.printLine("Inga kandidater matchar filtret du angav.");
    }
    public void printFilterResult(List<Candidate> result) {
        if (result.isEmpty()) {
            printFilterResultFail();
        } else {
            printFilterResultSuccess(result);
        }
    }
    //-------------------------------------------------------------------------------------------
    //---------------------------------BonusMetoden!--------------------------------------------------------------------
    //Inga kandidater uppfyller kravet
    public void printGroupedCandidatesByYearsOfExperienceEmpty(int yearsExp) {
        io.printLine("Inga kandidater uppfyller kravet på minst " + yearsExp + " års yrkeserfarenhet");
    }
    //Utskrift av rubriken
    public void printGroupedCandidatesByYearsOfExperienceHeader(int yearsExp) {
        io.printLine("\n--- Kandidater grupperade per bransch, minst (" + yearsExp + ") år yrkeserfarenhet.");
    }
    //Utskrift av den grupperade listan
    public void printGroupedCandidatesByYearsOfExperience(Map<String, List<String>> grouped) {
        grouped.forEach((industry, candidates) -> {
            io.printLine("\nBransch: " + industry);
            candidates.forEach(c -> io.printLine(" - " + c));
        });
    }

}
