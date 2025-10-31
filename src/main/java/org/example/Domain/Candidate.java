package org.example.Domain;
import org.example.Validation.Validator;
//Den här klassens ansvar är att representera en kandidat i systemet.
//Den fungerar som en domänmodell och inkapslar all data relaterad till en kandidat.
//Validering sker i konstruktorn via Validator, vilket säkerställer att objektet alltid skapas i ett giltigt tillstånd.
//Klassen följer (SRP) eftersom den endast hanterar data.
public class Candidate {
    private final String name;
    private final int age;
    private final String industry;
    private final int yearsOfExperience;

    public Candidate(String name, int age, String industry, int yearsOfExperience) {
        Validator.validateName(name);
        Validator.validateAge(age);
        Validator.validateIndustry(industry);
        Validator.validateYearsOfExperience(yearsOfExperience);

        this.name = name;
        this.age = age;
        this.industry = industry;
        this.yearsOfExperience = yearsOfExperience;
    }
    public String getName() {return name;}
    public int getAge() {return age;}
    public String getIndustry() {return industry;}
    public int getYearsOfExperience() {return yearsOfExperience;}

    @Override
    public String toString() {
        return name + " | Bransch: " + industry + " | Yrkeserfarenhet: " + yearsOfExperience + " år";
    }
}
