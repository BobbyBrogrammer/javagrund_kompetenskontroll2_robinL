package org.example.Validation;

/*
* Den här klassens uppgift är att validera användarinmatning, den ska enbart hantera validering.
* */
public class Validator {

    public static void validateName(String name) {
        if (name == null) {throw new IllegalArgumentException("Namn kan inte vara null!"); }
        name = name.trim();
        if (name.isBlank()) {throw new IllegalArgumentException("Namn kan inte vara tomt!"); }
        if (!name.matches("^[A-Za-zÅÄÖåäö\\- ]+$")) {
            throw new IllegalArgumentException("Namn får endast innehålla bokstäver, mellanslag och bindestreck. "); }
    }

    public static void validateAge(int age) {
        if (age < 0) {throw new IllegalArgumentException("Du kan inte ha en negativ ålder!"); }
        if (age < 18) {throw new IllegalArgumentException("Du är under 18, gå klart skolan först!"); }
    }

    public static void validateIndustry(String industry) {
        if (industry == null) {throw new IllegalArgumentException("Bransch kan inte vara null!"); }
        industry = industry.trim();
        if (industry.isBlank()) {throw new IllegalArgumentException("Bransch kan inte vara tomt!"); }
        if (!industry.matches("^[A-Za-zÅÄÖåäö\\- ]+$")) {
            throw new IllegalArgumentException("Bransch får endast innehålla bokstäver, mellanslag och bindestreck. ");
        }
    }

    public static void validateYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience < 0) {throw new IllegalArgumentException(
                "Du kan inte ha negativ erfarenhet, absolut minst 0 års erfarenhet godtas."); }
    }
}
