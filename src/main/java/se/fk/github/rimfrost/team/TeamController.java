package se.fk.github.rimfrost.team;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import se.fk.rimfrost.team.jaxrsspec.controllers.generatedsource.TeamControllerApi;
import se.fk.rimfrost.team.jaxrsspec.controllers.generatedsource.model.GetTeamMembersResponse;
import se.fk.rimfrost.team.jaxrsspec.controllers.generatedsource.model.Idtyp;
import se.fk.rimfrost.team.jaxrsspec.controllers.generatedsource.model.PostIndividTeamRequest;
import se.fk.rimfrost.team.jaxrsspec.controllers.generatedsource.model.PostIndividTeamResponse;
import se.fk.rimfrost.team.jaxrsspec.controllers.generatedsource.model.Team;

/**
 * Hardcoded stub implementation of {@link TeamControllerApi}.
 *
 * <p>Returns static test data as defined in {@code krav.md} (TEAM-FR-01, TEAM-FR-02).
 * Intended to allow consumers to integrate against a real HTTP endpoint before a live
 * data source is available.
 */
@ApplicationScoped
@Path("")
public class TeamController implements TeamControllerApi
{

   private static final UUID TYP_ID = HandlaggareIdentitet.TYP_ID;

   private static final Idtyp INDIVID_A = new Idtyp(TYP_ID, "111111111");
   private static final Idtyp INDIVID_B = new Idtyp(TYP_ID, "222222222");
   private static final Idtyp INDIVID_C = new Idtyp(TYP_ID, "333333333");

   private static final Team TEAM_STOCKHOLM = new Team(1, "Team Stockholm", "Stockholm");
   private static final Team TEAM_GOTEBORG = new Team(2, "Team Göteborg", "Göteborg");
   private static final Team TEAM_MALMO = new Team(3, "Team Malmö", "Malmö");
   private static final Team TEAM_UPPSALA = new Team(4, "Team Uppsala", "Uppsala");

   /** Maps teamId → members (TEAM-FR-01). */
   private static final Map<Integer, List<Idtyp>> TEAM_MEMBERS = Map.of(
         1, List.of(),
         2, List.of(INDIVID_A, INDIVID_C),
         3, List.of(INDIVID_B),
         4, List.of(INDIVID_A, INDIVID_B));

   /** Maps individ varde → teams (TEAM-FR-02). */
   private static final Map<String, List<Team>> INDIVID_TEAMS = Map.of(
         "111111111", List.of(TEAM_GOTEBORG, TEAM_UPPSALA),
         "222222222", List.of(TEAM_MALMO, TEAM_UPPSALA),
         "333333333", List.of(TEAM_GOTEBORG));

   /** Known teamIds, used for 404 detection. */
   private static final Set<Integer> KNOWN_TEAM_IDS = TEAM_MEMBERS.keySet();

   /**
    * Returns all members of the given team (TEAM-FR-01).
    *
    * @param teamId the team's unique ID
    * @return response containing the team's members
    * @throws NotFoundException if teamId is not recognised
    */
   @Override
   public @Valid GetTeamMembersResponse getTeamIndivider(Integer teamId)
   {
      if (!KNOWN_TEAM_IDS.contains(teamId))
      {
         throw new NotFoundException("Team not found: " + teamId);
      }
      return new GetTeamMembersResponse(TEAM_MEMBERS.get(teamId));
   }

   /**
    * Returns all teams the individ in the request body belongs to (TEAM-FR-02).
    *
    * <p>The identity is sent as {@code individ: {typId, varde}} in the body so that it never
    * appears in URLs or access logs. Missing fields and a non-UUID {@code typId} are rejected
    * with 400 by Jackson during deserialization. An empty body or explicit {@code null} values
    * reach this method and are rejected with 400 here (TEAM-FR-02.6).
    *
    * @param request the request; {@code individ.typId} must match the stub's {@code TYP_ID}
    * @return response containing the individ's teams
    * @throws BadRequestException if the body, {@code individ}, {@code typId} or {@code varde} is missing
    * @throws NotFoundException if typId or varde is not recognised
    */
   @Override
   public @Valid PostIndividTeamResponse postIndividTeam(PostIndividTeamRequest request)
   {
      Idtyp individ = request == null ? null : request.getIndivid();
      if (individ == null || individ.getTypId() == null || individ.getVarde() == null)
      {
         throw new BadRequestException("Request body with individ (typId, varde) is required");
      }
      if (!HandlaggareIdentitet.isKnownTyp(individ.getTypId()))
      {
         throw new NotFoundException("Unknown typId");
      }
      List<Team> teams = INDIVID_TEAMS.get(individ.getVarde());
      if (teams == null)
      {
         throw new NotFoundException("Individ not found for typId=" + individ.getTypId());
      }
      return new PostIndividTeamResponse(teams);
   }
}
