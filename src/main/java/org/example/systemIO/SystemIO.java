package org.example.systemIO;
import java.util.Scanner;
//Den här klassens ansvar är att hantera in och utmatning i konsolen.
//Den implementerar IIO gränssnittet, vilket följer (DIP) och gör det möjligt att byta in/utmatningskälla utan att
//påverka befintlig kod.
//Den används av InputHandler och OutputHandler för att kommunicera med användaren.
public class SystemIO implements IIO {
    private final Scanner sc = new Scanner(System.in);

    @Override
    public String readLine() {
        return sc.nextLine();
    }
    @Override
    public void printLine(String message) {
        System.out.println(message);
    }
}
