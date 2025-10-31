package org.example.Repository;
import org.example.Domain.Candidate;
import java.util.ArrayList;
import java.util.List;
//Den här klassens ansvar är att lagra och hantera kandidatdata.
//Den fungerar som ett datalager och följer (SRP) genom att endast fokusera på datahantering.
//Den används av CandidateService som ett datalager för att separera logik från lagring.
public class CandidateRepository implements ICandidateRepository {
    private final List<Candidate> candidates = new ArrayList<>();

    public void addCandidate(Candidate candidate) {
        candidates.add(candidate);
    }
    public boolean removeCandidate(String name) {
        return candidates.removeIf(c -> c.getName().equalsIgnoreCase(name));
    }
    public List<Candidate> showAllCandidates() {
        return new ArrayList<>(candidates);
    }
}
