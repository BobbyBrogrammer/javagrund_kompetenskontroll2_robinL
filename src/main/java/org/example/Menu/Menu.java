package org.example.Menu;
import org.example.Service.CandidateService;
import org.example.systemIO.IIO;
//Den här klassens ansvar är att visa huvudmenyn och hantera navigering mellan menyvalen.
//Den följer (SRP) genom att endast ansvara för struktur och flöde, inte logik.
//MenuMethods tar hand om funktionerna, vilket gör koden enklare att läsa och jobba med.
public class Menu {
    private final CandidateService service;
    private final IIO io;
    private final MenuMethods menuMethods;

    public Menu(CandidateService service, IIO io) {
        this.service = service;
        this.io = io;
        this.menuMethods = new MenuMethods(service, io);
    }

    public void run() {
        while (true) {
            io.printLine("\uD83D\uDCDCRekryteringsAppen Meny");
            io.printLine("1. Lägg till kandidat");
            io.printLine("2. Ta bort kandidat");
            io.printLine("3. Visa alla kandidater");
            io.printLine("4. Filtrera kandidater");
            io.printLine("5. Visa kandidater grupperade per bransch (BONUS)");
            io.printLine("0. Avsluta programmet");

            String choice = io.readLine().trim();

            switch (choice) {
                case "1" -> menuMethods.addCandidate();
                case "2" -> menuMethods.removeCandidate();
                case "3" -> menuMethods.showAllCandidates();
                case "4" -> menuMethods.filterCandidates();
                case "5" -> menuMethods.showGroupedCandidatesByYearsOfExperience();
                case "0" -> {
                    io.printLine("Programmet avslutas...");
                    return;
                }
                default -> io.printLine("Ogiltigt menyval. Försök igen ;)");

            }
        }
    }
}
