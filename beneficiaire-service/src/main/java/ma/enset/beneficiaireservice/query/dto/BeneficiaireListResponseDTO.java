package ma.enset.beneficiaireservice.query.dto;

import ma.enset.beneficiaireservice.query.entities.Beneficiaire;

import java.util.List;

public record BeneficiaireListResponseDTO(List<Beneficiaire> beneficiaires) {
}
