package se.fk.github.rimfrost.team;

import java.util.UUID;

/**
 * Delad validering av handläggar-identiteter (typId/varde), använd av
 * {@link TeamController}, så att stubbarna inte kan
 * hamna i otakt om vilken typId som räknas som en känd handläggare.
 */
final class HandlaggareIdentitet
{

   static final UUID TYP_ID = UUID.fromString("116759e4-18fd-4209-849c-90abbd257d22");

   private HandlaggareIdentitet()
   {
   }

   /**
    * Returnerar om angiven typId är den kända handläggare-typId:n. Kastar aldrig —
    * ett {@code null}-värde ger {@code false}.
    *
    * @param typId identitetens typ, från {@code individ.typId} i request-bodyn
    * @return true om typId matchar den kända handläggare-typId:n
    */
   static boolean isKnownTyp(UUID typId)
   {
      return TYP_ID.equals(typId);
   }
}
