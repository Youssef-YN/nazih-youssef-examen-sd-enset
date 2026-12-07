package ma.enset.beneficiaireservice.query.repository;

import ma.enset.beneficiaireservice.query.entities.Beneficiaire;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BeneficiaireRepository extends JpaRepository<Beneficiaire, String> {
    List<Beneficiaire> findByNomContainsIgnoreCase(String keyword);
}
