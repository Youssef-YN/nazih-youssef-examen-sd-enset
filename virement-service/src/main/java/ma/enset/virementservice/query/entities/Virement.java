package ma.enset.virementservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.*;
import ma.enset.virementservice.enums.EtatVirement;
import ma.enset.virementservice.enums.TypeVirement;

import java.time.Instant;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Virement {
    @Id
    private String id;
    private String beneficiaireId;
    private String ribSource;
    private double montant;
    private String description;
    private Instant date;
    @Enumerated(EnumType.STRING)
    private TypeVirement type;
    @Enumerated(EnumType.STRING)
    private EtatVirement etat;
}
