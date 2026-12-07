package ma.enset.virementservice.events;

import ma.enset.virementservice.enums.EtatVirement;

public record EtatVirementModifieEvent(String virementId, EtatVirement etat) {
}
