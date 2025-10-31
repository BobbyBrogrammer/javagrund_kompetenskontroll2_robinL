package org.example.Service;
import org.example.Domain.Candidate;
import org.example.Filters.ByIndustryAndYearsOfExperienceFilter;
import org.example.Filters.ByIndustryFilter;
import org.example.Filters.ByYearsOfExperienceFilter;
import org.example.Filters.CandidateFilter;
import org.example.Logger.AppLogger;
import org.example.Repository.ICandidateRepository;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
//Den här klassens ansvar är att hantera affärslogiken för kandidater, att lägga till, ta bort filtrera och sortera.
//Den följer (SRP) genom att endast fokusera på logiken kring kandidathantering och inte inmatning eller utskrift.
//Den samarbetar med CandidateRepository för att lagra data och med olika filterklasser som implementerar
//CandidateFilter, det gör det enkelt att lägga till nya filter utan att ändra befintlig kod (OCP).
public class CandidateService {
    private final ICandidateRepository repository;
    public CandidateService(ICandidateRepository repository) {
        this.repository = repository;
    }

    public void addCandidate(String name, int age, String industry, int yearsOfService) {
        Candidate candidate = new Candidate(name, age, industry, yearsOfService);
        repository.addCandidate(candidate);
        AppLogger.logAddedCandidate(name, age, industry, yearsOfService);
    }
    public boolean removeCandidate(String name) {
        boolean removed = repository.removeCandidate(name);
        if (removed) {
            AppLogger.logRemovedCandidate(name);
        } else {
            AppLogger.logCandidateNotFound(name);
        }
        return removed;
    }
    //Hämtar alla kandidater och returnerar en ny lista sorterad i alfabetisk ordning
    //Använder en stream-pipeline istället för en klassisk iteration för att skapa ett mer förklarande och lättläst dataflöde.
    //Istället för att sortera listan manuellt med loops eller Collections.sort().
    public List<Candidate> getAllSortedByName() {
        List<Candidate> candidates = repository.showAllCandidates().stream()
                //Mellanoperation: sorted()
                //Använder Comparator.comparing() för att jämföra kandidater baserat på namn.
                //String.CASE_INSENSITIVE_ORDER används för att ignorera skillnader mellan stora/små bokstäver.
                .sorted(Comparator.comparing(c -> c.getName(), String.CASE_INSENSITIVE_ORDER))
                //Terminaloperation: toList();
                //Samlar resultatet i en ny oföränderlig lista. Det gör koden tydlig, trådsäker och undviker
                //oavsiktliga förändringar av ursprunglig data.
                .toList();
        if (candidates.isEmpty()) {
            AppLogger.logShowAllCandidatesFail();
        } else {
            AppLogger.logShowAllCandidatesSuccess(candidates);
        }
        return candidates;
    }
    //Filtrerar och sorterar kandidater baserat på det filter som skickas in.
    //Stream-pipelinen gör koden mer förklarande, lätt att följa steg för steg och utbyggbar enligt SOLID-principerna
    //Varje steg har ett specifikt syfte: filtrering -> sortering -> insamling.
    public List<Candidate> filter(CandidateFilter filter) {
        List<Candidate> result = repository.showAllCandidates().stream()
                //Mellanoperation: filter()
                //Använder det abstrakta gränssnittet CandidateFilter (DIP) för att testa varje kandidat.
                //Genom att arbeta mot CandidateFilter gränssnittet kan nya filtertyper läggas till utan att ändra
                //metoden, vilket följer Open/Closed Principle(OCP)
                .filter(candidate -> filter.test(candidate))
                //Mellanoperation: sorted()
                //Sorterar de filtrerade kandidaterna i alfabetisk ordning baserat på deras namn.
                //String.CASE_INSENSITIVE_ORDER används för att ignorera skillnader mellan stora/små bokstäver.
                .sorted(Comparator.comparing(c -> c.getName(), String.CASE_INSENSITIVE_ORDER))
                //Terminaloperation: toList()
                //Samlar det filtrerade och sorterade resultatet i en ny oföränderlig lista. Det gör koden tydlig
                //trådsäker och undviker oavsiktliga förändingar i ursprunglig data.
                .toList();
        if (result.isEmpty()) {
            if (filter instanceof ByIndustryFilter byIndustry) {
                AppLogger.logFilterNoResults(byIndustry.getIndustry());
            }
            else if (filter instanceof ByYearsOfExperienceFilter byYears) {
                AppLogger.logFilterNoResults(byYears.getYearsOfExperience());
            }
            else if (filter instanceof ByIndustryAndYearsOfExperienceFilter byIndustryAndYears) {
                AppLogger.logFilterNoResults(byIndustryAndYears.getIndustry(), byIndustryAndYears.getYearsOfExperience());
            }
        } else {
            if (filter instanceof ByIndustryFilter byIndustry) {
                AppLogger.logFilterByIndustry(byIndustry.getIndustry());
            }
            else if (filter instanceof ByYearsOfExperienceFilter byYears) {
                AppLogger.logFilterByYearsOfExperience(byYears.getYearsOfExperience());
            }
            else if (filter instanceof ByIndustryAndYearsOfExperienceFilter byIndustryAndYears) {
                AppLogger.logFilterByIndustryAndYearsOfExperience(
                        byIndustryAndYears.getIndustry(),
                        byIndustryAndYears.getYearsOfExperience()
                );
            }
            else {
                AppLogger.logFilterSuccess(result.size());
            }
        }
        return result;
    }
    //ByIndustryAndYearsOfExperienceFilter används för logisk filtrering av kandidater inom applikationen
    //del av (DIP och OCP), medans groupNamesByIndustryWithMinExperience() är en separat analysmetod som kombinerar
    //filtrering,gruppering och transformation i en sammanhängande stream-pipeline.
    //Den senare alltså groupNamesByIndustryWithYearsOfExperience används främst för att visa min förståelse för hur
    //Stream API kan användas på ett mer förstående sätt för att bearbeta och presentera data.

    //BONUS METOD: Sammanhängande pipeline som filtrerar, grupperar och transformerar data!

    //Skapar en sammanhängande stream-pipeline som filtrerar, grupperar och transformerar kandidater.
    //Syftet är att gruppera kandidater per bransch, men endast inkludera de med minst X års erfarenhet.
    //Resultatet blir en Map där varje nyckel är en bransch och värdet är en lista med sorterade kandidater.

    //Varje steg i pipelinen har ett tydligt sfyte enligt SRP:
    //filter() filtrerar kandidaterna baserat på minsta erfarenhet
    //groupingBy() grupperar dem efter bransch.
    //collectingAndThen() tillåter en sortering och transformation av varje grupp.
    //map() används för att transformera varje kandidat till en läsbar textrepresentation.
    //toList() samlar resultatet i en oföränderlig lista för varje bransch
    public Map<String, List<String>> groupNamesByIndustryWithYearsOfExperience(int yearsOfExperience) {
        return repository.showAllCandidates().stream()
                //Mellanoperation: filter()
                //Tar endast kandidater som har minst "yearsOfExperience" år av erfarenhet.
                .filter(c -> c.getYearsOfExperience() >= yearsOfExperience)
                //Terminaloperation: collect() med groupingBy()
                //Grupperar kandidaterna per bransch och bearbetar varje grupp vidare
                .collect(Collectors.groupingBy(c ->
                        c.getIndustry(),
                        //Downstream collector: Samlar varje grupp i en lista, sorterar den i alfabetisk ordning och
                        //transformerar varje kandidat till text.
                        Collectors.collectingAndThen(Collectors.toList(), list ->
                                list.stream().sorted(Comparator.comparing(c ->
                                                c.getName(), String.CASE_INSENSITIVE_ORDER))
                                        .map(c -> c.toString())
                                        .toList())));
    }


}
