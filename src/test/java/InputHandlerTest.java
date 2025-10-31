import org.example.Inputs.InputHandler;
import org.example.systemIO.IIO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class InputHandlerTest {
    //-----------------------------------------readName-----------------------------------------------------------------
    @Test
    void givenValidNameInput_whenReadName_thenReturnName() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("Adam");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readName();

        assertEquals("Adam", result);
        verify(ioMock, atLeastOnce()).readLine();
    }
    @Test
    void givenBlankThenValidName_whenReadName_thenLoopUntilValidName() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("", "Adam");
        InputHandler handler = new InputHandler(ioMock);

        String result = handler.readName();
        assertEquals("Adam", result);
        verify(ioMock, times(2)).readLine();
    }
    @Test
    void givenNameWithWhitespace_whenReadName_thenTrimAndReturn() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("  Adam  ");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readName();

        assertEquals("Adam", result);
    }
    @Test
    void givenNameWithWhitespaceAndSpace_whenReadName_thenTrimAndReturn() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("  Klas Göran  ");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readName();

        assertEquals("Klas Göran", result);
    }
    @Test
    void givenInvalidName_whenReadName_thenLoopUntilValidName() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("Ad4am", "Adam");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readName();

        assertEquals("Adam", result);
        verify(ioMock, times(2)).readLine();
    }
    @Test
    void givenNameWithSpaceAndHyphen_whenReadName_thenReturnName() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("Klas-Göran Andersson");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readName();

        assertEquals("Klas-Göran Andersson", result);
    }
    //------------------------------------------------------------------------------------------------------------------
    //---------------------------------------------readAge--------------------------------------------------------------
    @Test
    void givenValidAge_whenReadAge_thenReturnAge() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("25");

        InputHandler handler = new InputHandler(ioMock);
        int result = handler.readAge();

        assertEquals(25, result);
    }
    @Test
    void givenInvalidAge_whenReadAge_thenLoopUntilValid() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("tjugofem", "25");

        InputHandler handler = new InputHandler(ioMock);
        int result = handler.readAge();

        assertEquals(25, result);
        verify(ioMock, times(2)).readLine();
    }
    @Test
    void givenNegativeAge_whenReadAge_thenLoopUntilValid() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("-5", "25");

        InputHandler handler = new InputHandler(ioMock);
        int result = handler.readAge();

        assertEquals(25, result);
        verify(ioMock, times(2)).readLine();
    }
    @Test
    void givenUnderAge_whenReadAge_thenLoopUntilValid() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("17", "25");

        InputHandler handler = new InputHandler(ioMock);
        int result = handler.readAge();

        assertEquals(25, result);
        verify(ioMock, times(2)).readLine();
    }
    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------readIndustry------------------------------------------------------------
    @Test
    void givenValidIndustry_whenReadIndustry_thenReturnIndustry() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("IT");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readIndustry();

        assertEquals("IT", result);
    }
    @Test
    void givenBlankIndustry_whenReadIndustry_thenLoopUntilValid() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("", "IT");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readIndustry();

        assertEquals("IT", result);
        verify(ioMock, times(2)).readLine();
    }
    @Test
    void givenIndustryWithWhitespace_whenReadIndustry_thenTrimAndReturn() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("  IT  ");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readIndustry();

        assertEquals("IT", result);
    }
    @Test
    void givenIndustryWithWhitespaceAndSpace_whenReadIndustry_thenTrimAndReturn() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("  Bygg och Anläggning  ");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readIndustry();

        assertEquals("Bygg och Anläggning", result);
    }
    @Test
    void givenInvalidIndustry_whenReadIndustry_thenLoopUntilValid() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("IT1337", "IT");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readIndustry();

        assertEquals("IT", result);
        verify(ioMock, times(2)).readLine();
    }
    @Test
    void givenIndustryWithSpaceAndHyphen_whenReadIndustry_thenReturnIndustry() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("Bygg- och Anläggning");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readIndustry();

        assertEquals("Bygg- och Anläggning", result);
    }
    //------------------------------------------------------------------------------------------------------------------
    //----------------------------------readYearsOfExperience-----------------------------------------------------------
    @Test
    void givenValidExperience_whenReadYearsOfExperience_thenReturnYearOfExperience() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("5");

        InputHandler handler = new InputHandler(ioMock);
        int result = handler.readYearsOfExperience();

        assertEquals(5, result);
    }
    @Test
    void givenInvalidCharsInExperience_whenReadYearsOfExperience_thenLoopUntilValid() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("fem", "5"); // NFE -> sedan giltigt

        InputHandler handler = new InputHandler(ioMock);
        int result = handler.readYearsOfExperience();

        assertEquals(5, result);
        verify(ioMock, times(2)).readLine();
    }
    @Test
    void givenNegativeExperience_whenReadYearsOfExperience_thenLoopUntilValid() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("-5", "5");

        InputHandler handler = new InputHandler(ioMock);
        int result = handler.readYearsOfExperience();

        assertEquals(5, result);
        verify(ioMock, times(2)).readLine();
    }
    @Test
    void givenZeroYearsExperience_whenReadYearsOfExperience_thenReturnYearsOfExperience() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("0");

        InputHandler handler = new InputHandler(ioMock);
        int result = handler.readYearsOfExperience();

        assertEquals(0, result);
    }
    //------------------------------------------------------------------------------------------------------------------
    //---------------------------------------readNameToRemove-----------------------------------------------------------
    @Test
    void givenValidNameInput_whenReadNameToRemove_thenReturnName() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("Adam");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readNameToRemove();

        assertEquals("Adam", result);
    }
    @Test
    void givenBlankThenValidName_whenReadNameToRemove_thenLoopUntilValidName() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("", "Adam");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readNameToRemove();

        assertEquals("Adam", result);
        verify(ioMock, times(2)).readLine();
    }
    @Test
    void givenInvalidName_whenReadNameToRemove_thenLoopUntilValidName() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("Ad4am", "Adam");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readNameToRemove();

        assertEquals("Adam", result);
    }
    @Test
    void givenNameWithSpaceAndHyphen_whenReadNameToRemove_thenReturnName() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("Klas-Göran Andersson");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readNameToRemove();

        assertEquals("Klas-Göran Andersson", result);
    }
    //------------------------------------------------------------------------------------------------------------------
    //-------------------------------------readFilterChoice-------------------------------------------------------------
    @Test
    void givenValidMenuChoice_whenReadFilterChoice_thenReturnChoice() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn("1");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readFilterChoice();

        assertEquals("1", result);
    }
    @Test
    void givenChoiceWithWhitespace_whenReadFilterChoice_thenTrimAndReturn() {
        IIO ioMock = mock(IIO.class);
        when(ioMock.readLine()).thenReturn(" 2 ");

        InputHandler handler = new InputHandler(ioMock);
        String result = handler.readFilterChoice();

        assertEquals("2", result);
    }
}
