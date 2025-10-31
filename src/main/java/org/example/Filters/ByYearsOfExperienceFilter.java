package org.example.Filters;
import org.example.Domain.Candidate;
//Den här klassens ansvar är att filtrera kandidater baserat på antal års yrkeserfarenhet.
//Följer OCP då nya filter enkelt kan läggas till utan att ändra befintlig kod.
//Arbetar mot det abstrakta gränssnittet CandidateFilter (DIP), vilket gör logiken lätt att testa och återanvända
//i CandidateService.
public class ByYearsOfExperienceFilter implements CandidateFilter {
    private final int yearsOfExperience;

    public ByYearsOfExperienceFilter(int yearsOfExperience) {this.yearsOfExperience = yearsOfExperience;}

    public int getYearsOfExperience() {return yearsOfExperience;}

    @Override
    public boolean test(Candidate candidate) {
        return candidate.getYearsOfExperience() >= yearsOfExperience;
    }
}
