package ma.enset.virementservice.query.repository;

import ma.enset.virementservice.query.entities.Virement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VirementRepository extends JpaRepository<Virement, String> {
}
