package org.example.Logger;
import org.example.Domain.Candidate;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import java.util.List;
//Den här klassens ansvar är att samla och hantera loggning på ett ställe.
//Den följer (SRP) genom att samla loggfunktionalitet på ett och samma ställe.
//Använder SLF4J för att logga viktiga händelser.
//Alla AppLogger-metoder är statiska eftersom klassen fungerar som en "utilit class" ingen instans behövs
//Alltså så behöver jag inte skriva "new AppLogger()" överallt
public class AppLogger {
    private static final Logger log = LoggerFactory.getLogger(AppLogger.class);

    private AppLogger() {}
    //Basmetoder för generell loggning (kan återanvändas av specifika loggmetoder)
    //Det används inte direkt i dagsläget, men är kvar för framtida utbyggnad.
    public static void info(String message) {
        log.info(message);
    }
    public static void warn(String message) {
        log.warn(message);
    }
    public static void error(String message) {log.error(message);}
    public static void error(String message, Exception ex) {
        log.error(message, ex);
    }

    //Metod som stödjer placeholders
    public static void warn (String message, Object... args) {
        log.warn(message, args);
    }
    public static void info (String message, Object... args) {
        log.info(message, args);
    }
    //Tillagd kandidat
    public static void logAddedCandidate(String name, int age, String industry, int yearsOfExperience) {
        log.info("Ny kandidat är tillagd: {}, {} (Ålder), {} (Bransch), {} års yrkeserfarenhet.",
                name, age, industry, yearsOfExperience );
    }
    //Borttagen kandidat
    public static void logRemovedCandidate(String name) {
        log.info("Tog bort kandidat: {}", name);
    }
    //Hittade ingen kandidat att ta bort
    public static void logCandidateNotFound(String name) {
        log.warn("Ingen kandidat med namnet {} hittades vid borttagning.", name);
    }
    //Hittar kandidater i showAllCandidates
    public static void logShowAllCandidatesSuccess(List<Candidate> candidates) {
        log.info("Visar alla kandidater i alfabetisk ordning ({} totalt):", candidates.size());
        candidates.forEach(c -> log.info("{}", c));
    }
    //Hittar INGA kandidater i showAllCandidates
    public static void logShowAllCandidatesFail() {
        log.warn("Listan är för nuvarande tom.");
    }
    //FilterMenyn inga resultat
    public static void logFilterNoResults(String industry) {
        log.warn("Inga kandidater hittades i filtreringen {}.", industry);
    }
    public static void logFilterNoResults(int yearsOfExperience) {
        log.warn("Inga kandidater hittades med minst {} års yrkeserfarenhet.", yearsOfExperience);
    }
    public static void logFilterNoResults(String industry, int yearsOfExperience) {
        log.warn("Inga kandidater hittades i branschen {} med minst {} års yrkeserfarenhet.", industry, yearsOfExperience);
    }
    //FilterByIndustry
    public static void logFilterByIndustry(String industry) {
        log.info("Filtrerade kandidater efter bransch: {}", industry);
    }
    //FilterByYearsOfExperience
    public static void logFilterByYearsOfExperience(int yearsOfExperience) {
        log.info("Filtrerade kandidater med minst {} års yrkeserfarenhet.", yearsOfExperience);
    }
    //FilterByIndustryAndYearsOfExperience
    public static void logFilterByIndustryAndYearsOfExperience(String industry, int yearsOfExperience) {
        log.info("Filtrerade kandidater i branschen {} med minst {} års yrkeserfarenhet.",industry, yearsOfExperience);
    }
    //Filter antal kandidater funna i filtreringen
    public static void logFilterSuccess(int count) {
        log.info("Filterresultat: {} kandidater hittades.", count);
    }

    //Bonusmetoden
    //Loggning vid tomt resultat
    public static void logshowGroupedCandidatesByYearsOfExperienceEmpty(int yearsExp) {
        log.warn("Inga kandidater hittades med minst {} års yrkeserfarenhet.", yearsExp);
    }
    //Loggning vid lyckad visning
    public static void logshowGroupedCandidatesByYearsOfExperienceSuccess(int yearsExp) {
        log.info("Visade kandidater grupperade per bransch med minst {} års yrkeserfarenhet.", yearsExp);
    }

}
