import org.example.Validation.Validator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ValidatorTest {
    //----------------------------------validateName------------------------------------------
    @Test
    void givenValidName_whenValidate_thenNoException() {
        assertDoesNotThrow(() -> Validator.validateName("Adam"));
    }
    @Test
    void givenNullName_whenValidate_thenThrowException() {
        assertThrows(IllegalArgumentException.class, () -> Validator.validateName(null));
    }
    @Test
    void givenBlankName_whenValidate_thenThrowException() {
        assertThrows(IllegalArgumentException.class, () -> Validator.validateName(" "));
    }
    @Test
    void givenInvalidInputInName_whenValidate_thenThrowException() {
        assertThrows(IllegalArgumentException.class, () -> Validator.validateName("Ad4m"));
    }
    //----------------------------------------------------------------------------------------
    //--------------------------------validateAge---------------------------------------------
    @Test
    void givenValidAge_whenValidate_thenNoException() {
        assertDoesNotThrow(() -> Validator.validateAge(25));
    }
    @Test
    void givenNegativeAge_whenValidate_thenThrowException() {
        assertThrows(IllegalArgumentException.class, () -> Validator.validateAge(-1));
    }
    @Test
    void givenUnderAgeLimit_whenValidate_thenThrowException() {
        assertThrows(IllegalArgumentException.class, () -> Validator.validateAge(17));
    }
    //-----------------------------------------------------------------------------------------
    //---------------------------------validateIndustry----------------------------------------
    @Test
    void givenValidIndustry_whenValidate_thenNoException() {
        assertDoesNotThrow(() -> Validator.validateIndustry("IT"));
    }
    @Test
    void givenNullIndustry_whenValidate_thenThrowException() {
        assertThrows(IllegalArgumentException.class, () -> Validator.validateIndustry(null));
    }
    @Test
    void givenBlankIndustry_whenValidate_thenThrowException() {
        assertThrows(IllegalArgumentException.class, () -> Validator.validateIndustry(" "));
    }
    //-----------------------------------------------------------------------------------------
    //------------------------------validateYearsOfExperience----------------------------------
    @Test
    void givenValidExperience_whenValidate_thenNoException() {
        assertDoesNotThrow(() -> Validator.validateYearsOfExperience(5));
    }
    @Test
    void givenNegativeExperience_whenValidate_thenThrowException() {
        assertThrows(IllegalArgumentException.class, () -> Validator.validateYearsOfExperience(-1));
    }
    //-----------------------------------------------------------------------------------------------


}
