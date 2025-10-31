package org.example.Inputs;
import org.example.Validation.Validator;
import org.example.Logger.AppLogger;
import org.example.systemIO.IIO;
//Den här klassens ansvar är att hantera och validera användarens inmatning. Den följer (SRP) genom att endast fokusera
//på att läsa in och validera data, och följer (DIP) eftersom den arbetar mot gränssnittet IIO istället för System.in.
//Det gör att inmatningskällan enkelt skulle kunna bytas ut mot t.ex en textfil, utan att påverka befintlig kod.
public class InputHandler {
    private final IIO io;

    public InputHandler(IIO io) {
        this.io = io;
    }

    public String readName() {
        while (true) {
            io.printLine("Namn: ");
            String name = io.readLine().trim();
            try {
                Validator.validateName(name);
                return name;
            } catch (IllegalArgumentException ex) {
                io.printLine("Fel: " + ex.getMessage());
                AppLogger.warn("Ogiltigt namn: {}", ex.getMessage());
            }
        }
    }
    public int readAge() {
        while (true) {
            io.printLine("Ålder: ");
            try {
                int age = Integer.parseInt(io.readLine().trim());
                Validator.validateAge(age);
                return age;
            } catch (NumberFormatException ex) {
                io.printLine("Du måste ange heltal(siffror) när du skriver in din ålder.");
                AppLogger.warn("Felaktig inmatning vid ålder: {}", ex.getMessage());
            } catch (IllegalArgumentException ex) {
                io.printLine("Fel: " + ex.getMessage());
                AppLogger.warn("Ogiltig ålder: {}", ex.getMessage());
            }
        }
    }
    public String readIndustry() {
        while (true) {
            io.printLine("Bransch: ");
            String industry = io.readLine().trim();
            try {
                Validator.validateIndustry(industry);
                return industry;
            } catch (IllegalArgumentException ex) {
                io.printLine("Fel: " + ex.getMessage());
                AppLogger.warn("Ogiltig bransch: {}", ex.getMessage());
            }
        }
    }
    public int readYearsOfExperience() {
        while (true) {
            io.printLine("Yrkeserfarenhet i år: ");
            try {
                int yearsOfExperience = Integer.parseInt(io.readLine().trim());
                Validator.validateYearsOfExperience(yearsOfExperience);
                return yearsOfExperience;
            } catch (NumberFormatException ex) {
                io.printLine("Du måste ange heltal(siffror) när du skriver in din yrkeserfarenhet (år).");
                AppLogger.warn("Ogiltig yrkeserfarenhet: {}", ex.getMessage());
            } catch (IllegalArgumentException ex) {
                io.printLine("Fel: " + ex.getMessage());
                AppLogger.warn("Fel: Ogiltig yrkeserfarenhet {}", ex.getMessage());
            }
        }
    }
    public String readNameToRemove() {
        while (true) {
            io.printLine("Ange namn på den kandidat du vill ta bort: ");
            String name = io.readLine().trim();
            try {
                Validator.validateName(name);
                return name;
            } catch (IllegalArgumentException ex) {
                io.printLine("Fel: " + ex.getMessage());
                AppLogger.warn("Ogiltigt namn: {} ", ex.getMessage());
            }
        }
    }
    public String readFilterChoice() {
        return io.readLine().trim();
    }

}
