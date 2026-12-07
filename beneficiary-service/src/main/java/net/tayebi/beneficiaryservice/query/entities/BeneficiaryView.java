package net.tayebi.beneficiaryservice.query.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.tayebi.beneficiaryservice.enums.PersonType;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BeneficiaryView {
    @Id
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    @Enumerated(EnumType.STRING)
    private PersonType personType;
}
