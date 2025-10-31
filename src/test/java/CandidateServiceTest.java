import org.example.Domain.Candidate;
import org.example.Filters.ByIndustryAndYearsOfExperienceFilter;
import org.example.Filters.ByIndustryFilter;
import org.example.Filters.ByYearsOfExperienceFilter;

import org.example.Repository.ICandidateRepository;
import org.example.Service.CandidateService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CandidateServiceTest {
    //-----------------------------------addCandidate----------------------------------------
    @Test
    void givenValidCandidate_whenAddCandidate_thenCandidateIsSavedInRepo() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        service.addCandidate("Adam", 25, "IT", 2);

        ArgumentCaptor<Candidate> captor = ArgumentCaptor.forClass(Candidate.class);
        verify(repoMock, times(1)).addCandidate(captor.capture());

        Candidate added = captor.getValue();
        assertEquals("Adam", added.getName());
        assertEquals(25, added.getAge());
        assertEquals("IT", added.getIndustry());
        assertEquals(2, added.getYearsOfExperience());
    }
    @Test
    void givenInvalidCandidate_whenAddCandidate_thenThrowException() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        assertThrows(IllegalArgumentException.class, () ->
                service.addCandidate("", 25, "IT", 2));
        verify(repoMock, never()).addCandidate(any());
    }
    //-------------------------------------------------------------------------------------------
    //-------------------------------removeCandidate---------------------------------------------
    @Test
    void givenExistingCandidate_whenRemove_thenReturnTrue() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        when(repoMock.removeCandidate("Adam")).thenReturn(true);

        boolean result = service.removeCandidate("Adam");
        assertTrue(result);
        verify(repoMock, times(1)).removeCandidate("Adam");
    }
    @Test
    void givenNoneExistingCandidate_whenRemove_thenReturnFalse() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        when(repoMock.removeCandidate("Unknown")).thenReturn(false);

        boolean result = service.removeCandidate("Unknown");
        assertFalse(result);
        verify(repoMock, times(1)).removeCandidate("Unknown");

    }
    //------------------------------------------------------------------------------------------------
    //--------------------------------getAllSortedByName----------------------------------------------
    @Test
    void givenGetAllSortedByName_whenSorting_thenReturnsAlphabeticallySorted() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        Candidate c1 = new Candidate("Calle", 27, "IT", 3);
        Candidate c2 = new Candidate("Alfons", 25, "Elektriker", 2);
        Candidate c3 = new Candidate("Dennis", 24, "Bygg", 1);

        when(repoMock.showAllCandidates()).thenReturn(List.of(c1,c2,c3));

        List<Candidate> result = service.getAllSortedByName();
        assertEquals(3, result.size());
        assertEquals("Alfons", result.get(0).getName());
        assertEquals("Calle", result.get(1).getName());
        assertEquals("Dennis", result.get(2).getName());
        verify(repoMock, times(1)).showAllCandidates();
    }
    @Test
    void givenNoCandidates_whenGetAllSortedByName_thenReturnsEmptyList() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        when(repoMock.showAllCandidates()).thenReturn(List.of());

        List<Candidate> result = service.getAllSortedByName();
        assertTrue(result.isEmpty());
        verify(repoMock, times(1)).showAllCandidates();
    }
    //------------------------------------------------------------------------------------------------
    //--------------------------------------filterByIndustry------------------------------------------
    @Test
    void givenCandidates_whenFilterByIndustry_thenReturnOnlyMatchingOnes() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        Candidate c1 = new Candidate("Adam", 27, "IT", 5);
        Candidate c2 = new Candidate("David", 25,"Elektriker", 3);
        Candidate c3 = new Candidate("Lennart", 42, "IT", 12);

        when(repoMock.showAllCandidates()).thenReturn(List.of(c1,c2,c3));

        List<Candidate> result = service.filter(new ByIndustryFilter("IT"));
        assertEquals(2, result.size());
        assertTrue(result.contains(c1));
        assertTrue(result.contains(c3));
        assertFalse(result.contains(c2));
        verify(repoMock, times(1)).showAllCandidates();
    }
    @Test
    void givenCandidates_whenFilterByIndustry_thenReturnAlphabeticallySorted() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        Candidate c1 = new Candidate("Erik", 27, "IT", 5);
        Candidate c2 = new Candidate("David", 25,"IT", 3);
        Candidate c3 = new Candidate("Adam", 42, "IT", 12);

        when(repoMock.showAllCandidates()).thenReturn(List.of(c1,c2,c3));

        List<Candidate> result = service.filter(new ByIndustryFilter("IT"));
        assertEquals("Adam", result.get(0).getName());
        assertEquals("David", result.get(1).getName());
        assertEquals("Erik", result.get(2).getName());
        verify(repoMock, times(1)).showAllCandidates();
    }
    @Test
    void givenCamelCaseIndustryInput_whenFilter_thenStillWorks() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        Candidate c1 = new Candidate("Adam", 27, "IT", 3);

        when(repoMock.showAllCandidates()).thenReturn(List.of(c1));

        List<Candidate> result = service.filter(new ByIndustryFilter("iT"));
        assertEquals(1, result.size());
        verify(repoMock, times(1)).showAllCandidates();
    }
    //------------------------------------------------------------------------------------------------
    //--------------------------------filterByYearsOfExperience---------------------------------------
    @Test
    void givenCandidates_whenFilterByYearsOfExperience_thenReturnOnlyMatchingOnes() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        Candidate c1 = new Candidate("Adam", 34, "IT", 4);
        Candidate c2 = new Candidate("Calle", 25, "IT", 2);
        Candidate c3 = new Candidate("Örjan", 42 , "IT", 13);

        when(repoMock.showAllCandidates()).thenReturn(List.of(c1,c2,c3));

        List<Candidate> result = service.filter(new ByYearsOfExperienceFilter(3));
        assertEquals(2, result.size());
        assertTrue(result.contains(c1));
        assertTrue(result.contains(c3));
        assertFalse(result.contains(c2));
        verify(repoMock, times(1)).showAllCandidates();
    }
    @Test
    void givenNoMatching_whenFilterbyYearsOfExperience_thenReturnEmptyList() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        Candidate c1 = new Candidate("Adam", 34, "IT", 4);
        Candidate c2 = new Candidate("Calle", 25, "IT", 2);

        when(repoMock.showAllCandidates()).thenReturn(List.of(c1,c2));

        List<Candidate> result = service.filter(new ByYearsOfExperienceFilter(5));
        assertTrue(result.isEmpty());
        verify(repoMock, times(1)).showAllCandidates();
    }
    @Test
    void given_Candidates_whenFilterByYearsOfExperience_thenReturnAlphabeticallySorted() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        Candidate c1 = new Candidate("Adam", 34, "IT", 4);
        Candidate c2 = new Candidate("Calle", 25, "IT", 4);
        Candidate c3 = new Candidate("Örjan", 42 , "IT", 4);

        when(repoMock.showAllCandidates()).thenReturn(List.of(c1,c2,c3));

        List<Candidate> result = service.filter(new ByYearsOfExperienceFilter(4));
        assertEquals("Adam", result.get(0).getName());
        assertEquals("Calle", result.get(1).getName());
        assertEquals("Örjan", result.get(2).getName());
        verify(repoMock, times(1)).showAllCandidates();
    }
    //------------------------------------------------------------------------------------------
    //--------------------------filterByIndustryAndYearsOfExperience----------------------------
    @Test
    void givenCandidates_whenFilterByIndustryAndYearsOfExperience_thenReturnMatchingOnes() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        Candidate c1 = new Candidate("Adam", 34, "IT", 4);
        Candidate c2 = new Candidate("Calle", 25, "Bygg", 2);
        Candidate c3 = new Candidate("Örjan", 42 , "IT", 8);
        Candidate c4 = new Candidate("Fredrik", 35 , "IT", 6);

        when(repoMock.showAllCandidates()).thenReturn(List.of(c1,c2,c3,c4));

        List<Candidate> result = service.filter(new ByIndustryAndYearsOfExperienceFilter(
                "IT", 5));
        assertEquals(2, result.size());
        assertTrue(result.contains(c3));
        assertTrue(result.contains(c4));
        assertFalse(result.contains(c1));
        assertFalse(result.contains(c2));
        verify(repoMock, times(1)).showAllCandidates();
    }
    @Test
    void givenCandidates_whenNoMatchFilterByIndustryAndYearsOfExperience_thenReturnEmptyList() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        Candidate c1 = new Candidate("Adam", 34, "IT", 4);
        Candidate c2 = new Candidate("Calle", 25, "Bygg", 2);
        Candidate c3 = new Candidate("Örjan", 42 , "IT", 8);
        Candidate c4 = new Candidate("Fredrik", 35 , "IT", 6);

        when(repoMock.showAllCandidates()).thenReturn(List.of(c1,c2,c3,c4));

        List<Candidate> result = service.filter(new ByIndustryAndYearsOfExperienceFilter(
                "IT", 10));

        assertTrue(result.isEmpty());
        verify(repoMock, times(1)).showAllCandidates();
    }
    @Test
    void givenCandidates_whenFilterByIndustryAndYearsOfExperience_thenReturnAlphabeticallySorted() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        Candidate c1 = new Candidate("Adam", 34, "IT", 4);
        Candidate c2 = new Candidate("Örjan", 42 , "IT", 8);
        Candidate c3 = new Candidate("Fredrik", 35 , "IT", 6);

        when(repoMock.showAllCandidates()).thenReturn(List.of(c1,c2,c3));

        List<Candidate> result = service.filter(new ByIndustryAndYearsOfExperienceFilter(
                "IT", 4));
        assertEquals("Adam", result.get(0).getName());
        assertEquals("Fredrik", result.get(1).getName());
        assertEquals("Örjan", result.get(2).getName());
        verify(repoMock, times(1)).showAllCandidates();
    }
    @Test
    void givenCamelCase_whenFilterByIndustryAndYearsOfExperience_thenStillWorks() {
        ICandidateRepository repoMock = mock(ICandidateRepository.class);
        CandidateService service = new CandidateService(repoMock);

        Candidate c1 = new Candidate("Adam", 34, "IT", 4);
        Candidate c2 = new Candidate("Örjan", 42 , "IT", 8);
        Candidate c3 = new Candidate("Fredrik", 35 , "IT", 6);

        when(repoMock.showAllCandidates()).thenReturn(List.of(c1,c2,c3));

        List<Candidate> result = service.filter(new ByIndustryAndYearsOfExperienceFilter(
                "iT",5));
        assertEquals(2, result.size());
        assertTrue(result.contains(c2));
        assertTrue(result.contains(c3));
        verify(repoMock, times(1)).showAllCandidates();
    }
    //--------------------------------------------------------------------------------------------


}
