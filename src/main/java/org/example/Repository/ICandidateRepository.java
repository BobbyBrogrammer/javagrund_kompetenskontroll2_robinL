package org.example.Repository;
import org.example.Domain.Candidate;
import java.util.List;
//Den här klassens ansvar är att definiera ett abstrakt kontrakt för lagring och hantering av kandidater.
//Den följer (DIP) eftersom CandidateService arbetar mot detta gränssnitt istället för en konkret implementation.
//Det gör att datalagringen kan bytas ut t.ex från minne till databas, utan att påverka den befintliga logiken.
//Gränssnittet följer även SRP genom att endast beskriva hur kandidatdata ska hanteras.
public interface ICandidateRepository {
    void addCandidate(Candidate candidate);
    boolean removeCandidate(String name);
    List<Candidate> showAllCandidates();
}
