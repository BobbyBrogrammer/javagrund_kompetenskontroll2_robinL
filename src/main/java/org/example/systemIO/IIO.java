package org.example.systemIO;
//Den här klassens ansvar är att definiera en gemensam struktur för in och utmatning i applikationen.
//Den följer (DIP) genom att abstrahera bort konkreta implementationer som System.in och System.out.
//Det gör att InputHandler och OutputHandler kan arbeta mot samma abstraktion utan att vara beroende av en specifik
//källa. Systemet blir mer flexibelt och enkelt att bygga ut.
public interface IIO {
    String readLine();
    void printLine(String message);
}
