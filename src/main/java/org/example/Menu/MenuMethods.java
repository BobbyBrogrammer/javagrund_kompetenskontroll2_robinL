package org.example.Menu;
import org.example.Domain.Candidate;
import org.example.Filters.ByIndustryAndYearsOfExperienceFilter;
import org.example.Filters.ByIndustryFilter;
import org.example.Filters.ByYearsOfExperienceFilter;
import org.example.Inputs.InputHandler;
import org.example.Logger.AppLogger;
import org.example.Outputs.OutputHandler;
import org.example.Service.CandidateService;
import org.example.systemIO.IIO;
import java.util.List;
import java.util.Map;
//Den här klassens ansvar är att hantera alla menyvalens funktioner, som att lägga till, filtrera och visa kandidater.
//Den samarbetar med InputHandler, OutputHandler och CandidateService för att följa (SRP).
//Varje del har sitt ansvar: InputHandlar tar hand om inmatning, OutputHandler om utskrift och CandidateService har
//hand om själva logiken.
public class MenuMethods {
    private final InputHandler input;
    private final CandidateService service;
    private final OutputHandler output;

    public MenuMethods(CandidateService service, IIO io) {
        this.service = service;
        this.input = new InputHandler(io);
        this.output = new OutputHandler(io);
    }
    protected void addCandidate() {
        String name = input.readName();
        int age = input.readAge();
        String industry = input.readIndustry();
        int yearsOfExperience = input.readYearsOfExperience();
        service.addCandidate(name, age, industry, yearsOfExperience);
        output.printCandidateAdded(name);
    }
    protected void removeCandidate() {
        String name = input.readNameToRemove();
        boolean removed = service.removeCandidate(name);
        if (removed) {
            output.printRemovedCandidateSuccess(name);
        } else {
            output.printRemoveCandidateFail(name);
        }
    }
    protected void showAllCandidates() {
        List<Candidate> candidates = service.getAllSortedByName();
        if (candidates.isEmpty()) {
            output.printShowAllCandidatesFail();
        } else {
            output.printShowAllCandidatesSuccess(candidates);
        }
    }
    protected  void filterCandidates() {
        output.printFilterMenu();
        String choice = input.readFilterChoice();

        switch (choice) {
            case "1" -> filterByIndustry();
            case "2" -> filterByYearsOfExperience();
            case "3" -> filterByIndustryAndYearsOfExperience();
            default -> output.printInvalidFilterMenuChoice();
        }
    }
    //Hjälp metoder till filterCandidates!
    private void filterByIndustry() {
        String industry = input.readIndustry();
        List<Candidate> result = service.filter(new ByIndustryFilter(industry));
        output.printFilterResult(result);
    }
    private void filterByYearsOfExperience() {
        int yearsOfExperience = input.readYearsOfExperience();
        List<Candidate> result = service.filter(new ByYearsOfExperienceFilter(yearsOfExperience));
        output.printFilterResult(result);
    }
    private void filterByIndustryAndYearsOfExperience() {
        String industry = input.readIndustry();
        int yearsOfExperience = input.readYearsOfExperience();
        List<Candidate> result = service.filter(new ByIndustryAndYearsOfExperienceFilter(industry,yearsOfExperience));
        output.printFilterResult(result);
    }
    //Bonus metoden som uppfyller filtrering, gruppering och transformering av data!
    protected void showGroupedCandidatesByYearsOfExperience() {
        int yearsExp = input.readYearsOfExperience();
        Map<String, List<String>> grouped = service.groupNamesByIndustryWithYearsOfExperience(yearsExp);
        if (grouped.isEmpty()) {
            output.printGroupedCandidatesByYearsOfExperienceEmpty(yearsExp);
            AppLogger.logshowGroupedCandidatesByYearsOfExperienceEmpty(yearsExp);
            return;
        }
        output.printGroupedCandidatesByYearsOfExperienceHeader(yearsExp);
        output.printGroupedCandidatesByYearsOfExperience(grouped);
        AppLogger.logshowGroupedCandidatesByYearsOfExperienceSuccess(yearsExp);
    }
}
