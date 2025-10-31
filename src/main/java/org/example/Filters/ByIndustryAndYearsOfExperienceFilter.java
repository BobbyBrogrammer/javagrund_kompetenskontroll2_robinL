package org.example.Filters;
import org.example.Domain.Candidate;
//Den här klassens ansvar är att kombinera filtreringen baserat på både bransch och minsta antal års yrkeserfarenhet.
//Den utökar filtreringslogiken utan att ändra befintliga klasser (OCP) och visar hur flera kriterier kan kombineras
//på ett tydligt och återanvändbart sätt.
public class ByIndustryAndYearsOfExperienceFilter implements CandidateFilter {
    private final String industry;
    private final int yearsOfExperience;

    public ByIndustryAndYearsOfExperienceFilter(String industry, int yearsOfExperience) {
        this.industry = industry;
        this.yearsOfExperience = yearsOfExperience;
    }
    public String getIndustry() {return industry;}
    public int getYearsOfExperience() {return yearsOfExperience;}

    @Override
    public boolean test(Candidate candidate) {
        return candidate.getIndustry().equalsIgnoreCase(industry) &&
                candidate.getYearsOfExperience() >= yearsOfExperience;
    }
}
