package ma.enset.beneficiaireservice.events;

import ma.enset.beneficiaireservice.enums.TypePersonne;

public record BeneficiaireCreeEvent(String beneficiaireId, String nom, String prenom, String rib, TypePersonne type) {
}
