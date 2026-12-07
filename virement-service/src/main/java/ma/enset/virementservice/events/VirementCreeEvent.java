package ma.enset.virementservice.events;

import ma.enset.virementservice.enums.EtatVirement;
import ma.enset.virementservice.enums.TypeVirement;

public record VirementCreeEvent(
        String virementId,
        String beneficiaireId,
        String ribSource,
        double montant,
        String description,
        TypeVirement type,
        EtatVirement etat) {
}
