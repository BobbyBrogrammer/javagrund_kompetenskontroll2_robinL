package org.example.Filters;
import org.example.Domain.Candidate;
//Den här klassens ansvar är att filtrera kandidater baserat på deras bransch.
//Följer OCP då nya filter enkelt kan läggas till utan att ändra befintlig kod.
//Arbetar mot det abstrakta gränssnittet CandidateFilter (DIP), vilket gör logiken lätt att testa och återanvända
//i CandidateService.
public class ByIndustryFilter implements CandidateFilter {
    private final String industry;

    public ByIndustryFilter(String industry) {this.industry = industry;}

    public String getIndustry() {return industry;}

    @Override
    public boolean test(Candidate candidate) {
        return candidate.getIndustry().equalsIgnoreCase(industry);
    }
}
