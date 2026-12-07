package ma.enset.beneficiaireservice.commands.dto;

import ma.enset.beneficiaireservice.enums.TypePersonne;

public record CreerBeneficiaireRequestDTO(String nom, String prenom, String rib, TypePersonne type) {
}
