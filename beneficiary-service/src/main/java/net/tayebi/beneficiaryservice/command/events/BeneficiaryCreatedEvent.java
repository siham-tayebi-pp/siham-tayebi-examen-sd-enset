package net.tayebi.beneficiaryservice.command.events;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.tayebi.beneficiaryservice.enums.PersonType;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class BeneficiaryCreatedEvent {
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;
}
