package org.example.Filters;
import org.example.Domain.Candidate;
//Den här klassens ansvar är att definiera en abstrakt struktur för filtrering av kandidater.
//Den följer (DIP) genom att CandidateService arbetar mot denna abstraktion istället för specifika filterklasser.
//Det gör systemet flexibelt och enkelt att bygga ut (OCP), då nya filter kan läggas till utan att ändra befintlig kod.
public interface CandidateFilter {
    boolean test(Candidate candidate);
}
