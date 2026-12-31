package dev.lawrencejohn.footballmanagement.services;

import dev.lawrencejohn.footballmanagement.data.repositories.TeamRepository;
import dev.lawrencejohn.footballmanagement.dtos.requests.CreateTeamRequest;
import dev.lawrencejohn.footballmanagement.dtos.responses.TeamResponse;
import dev.lawrencejohn.footballmanagement.exceptions.InvalidTeamDataException;
import dev.lawrencejohn.footballmanagement.exceptions.TeamAlreadyExistsException;
import dev.lawrencejohn.footballmanagement.exceptions.TeamNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TeamServiceImplTest {

    @Autowired
    private TeamService teamService;

    @Autowired
    private TeamRepository teamRepository;

    @BeforeEach
    public void setUp() {
        teamRepository.deleteAll();
    }

    @Test
    public void testThatCreateTeamSuccessfullyCreatesTeam() {
        assertEquals(0, teamRepository.count());

        CreateTeamRequest request = new CreateTeamRequest();
        request.setName("Lagos United");
        request.setDescription("A local football team");

        TeamResponse savedTeam = teamService.createTeam(request);

        assertNotNull(savedTeam.getId());
        assertEquals(request.getName(), savedTeam.getName());
        assertEquals(request.getDescription(), savedTeam.getDescription());
        assertTrue(teamRepository.existsById(savedTeam.getId()));
        assertEquals(1, teamRepository.count());
    }

    @Test
    public void testThatCreateTeamWithExistingNameThrowsException() {
        assertEquals(0, teamRepository.count());

        CreateTeamRequest request = new CreateTeamRequest();
        request.setName("Lagos United");
        request.setDescription("A local football team");
        teamService.createTeam(request);

        assertThrows(TeamAlreadyExistsException.class, ()-> teamService.createTeam(request));
        assertEquals(1, teamRepository.count());
    }

    @Test
    public void testThatCreateTeamWithNullNameThrowsException() {
        assertEquals(0, teamRepository.count());

        CreateTeamRequest request = new CreateTeamRequest();
        request.setName(null);
        request.setDescription("A local football team");

        assertThrows(InvalidTeamDataException.class, ()-> teamService.createTeam(request));
        assertEquals(0, teamRepository.count());
    }

    @Test
    public void testThatCreateTeamWithEmptyNameThrowsException() {
        assertEquals(0, teamRepository.count());

        CreateTeamRequest request = new CreateTeamRequest();
        request.setName("");
        request.setDescription("A local football team");

        assertThrows(InvalidTeamDataException.class, ()-> teamService.createTeam(request));
        assertEquals(0, teamRepository.count());
    }

    @Test
    public void testThatCreateTeamWithBlankNameThrowsException() {
        assertEquals(0, teamRepository.count());

        CreateTeamRequest request = new CreateTeamRequest();
        request.setName("   ");
        request.setDescription("A local football team");

        assertThrows(InvalidTeamDataException.class, ()-> teamService.createTeam(request));
        assertEquals(0, teamRepository.count());
    }

    @Test
    public void testThatGetTeamByIdReturnsTeam() {
        assertEquals(0, teamRepository.count());

        CreateTeamRequest request = new CreateTeamRequest();
        request.setName("Lagos United");
        request.setDescription("A local football team");

        TeamResponse savedTeam = teamService.createTeam(request);
        TeamResponse foundTeam = teamService.getTeamById(savedTeam.getId());

        assertNotNull(foundTeam);
        assertEquals(savedTeam.getId(), foundTeam.getId());
        assertEquals(savedTeam.getName(), foundTeam.getName());
        assertEquals(savedTeam.getDescription(), foundTeam.getDescription());
        assertEquals(1, teamRepository.count());

    }

    @Test
    public void testThatGetTeamByIdWithUnknownIdThrowsException() {
        assertThrows(TeamNotFoundException.class, () -> teamService.getTeamById("unknown-team-id"));
        assertEquals(0, teamRepository.count());
    }

    @Test
    public void testThatGetTeamByIdWithNullIdThrowsException() {
        assertThrows(InvalidTeamDataException.class, () -> teamService.getTeamById(null));
        assertEquals(0, teamRepository.count());
    }

    @Test
    public void testThatGetTeamByIdWithEmptyIdThrowsException() {
        assertThrows(InvalidTeamDataException.class, () -> teamService.getTeamById(""));
        assertEquals(0, teamRepository.count());
    }

    @Test
    public void testThatGetTeamByIdWithBlankIdThrowsException() {
        assertThrows(InvalidTeamDataException.class, () -> teamService.getTeamById("   "));
        assertEquals(0, teamRepository.count());
    }

    @Test
    public void testThatGetTeamByIdReturnsCorrectTeam() {
        assertEquals(0, teamRepository.count());

        CreateTeamRequest firstRequest = new CreateTeamRequest();
        firstRequest.setName("Lagos United");

        CreateTeamRequest secondRequest = new CreateTeamRequest();
        secondRequest.setName("Abuja City");

        TeamResponse firstTeam = teamService.createTeam(firstRequest);
        TeamResponse secondTeam = teamService.createTeam(secondRequest);

        TeamResponse foundTeam = teamService.getTeamById(secondTeam.getId());

        assertEquals(secondTeam.getId(), foundTeam.getId());
        assertEquals("Abuja City", foundTeam.getName());
        assertNotEquals(firstTeam.getId(), foundTeam.getId());
        assertEquals(2, teamRepository.count());
    }

    @Test
    public void testThatGetAllTeamsReturnsTeams() {
        assertEquals(0, teamRepository.count());

        CreateTeamRequest firstRequest = new CreateTeamRequest();
        firstRequest.setName("Lagos United");

        CreateTeamRequest secondRequest = new CreateTeamRequest();
        secondRequest.setName("Abuja City");

        teamService.createTeam(firstRequest);
        teamService.createTeam(secondRequest);

        List<TeamResponse> teams = teamService.getAllTeams();

        assertNotNull(teams);
        assertEquals(2, teams.size());
    }

    @Test
    public void testThatGetAllTeamsReturnsEmptyList() {

        List<TeamResponse> teams = teamService.getAllTeams();

        assertNotNull(teams);
        assertTrue(teams.isEmpty());
    }

    @Test
    public void testThatGetAllTeamsReturnsOneTeam() {

        CreateTeamRequest request = new CreateTeamRequest();
        request.setName("Lagos United");

        teamService.createTeam(request);

        List<TeamResponse> teams = teamService.getAllTeams();

        assertEquals(1, teams.size());
        assertEquals("Lagos United", teams.get(0).getName());
    }
}