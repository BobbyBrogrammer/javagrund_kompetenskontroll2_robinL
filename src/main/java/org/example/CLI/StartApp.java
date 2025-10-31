package org.example.CLI;
import org.example.Menu.Menu;
import org.example.Repository.CandidateRepository;
import org.example.Service.CandidateService;
import org.example.systemIO.IIO;
import org.example.systemIO.SystemIO;
//Den här klassens ansvar är att starta och koppla ihop hela applikationen.
//Den skapar objekt, Repository, Service, IO hantering och Meny, och injicerar dem i varandra vilket följer (DIP)
//genom att varje komponent arbetar mot ett gränssnitt istället för konkreta implementationer.
//Den här klassen har bara ett ansvar (SRP) att initiera och starta programmet.
public class StartApp {
    public static void main(String[] args) {
        IIO io = new SystemIO();
        CandidateRepository repo = new CandidateRepository();
        CandidateService service = new CandidateService(repo);
        new Menu(service, io).run();
  }
}