package net.tayebi.beneficiaryservice.command.commandes;


import lombok.AllArgsConstructor;
import lombok.Getter;
import net.tayebi.beneficiaryservice.enums.PersonType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class CreateBeneficiaryCommand {
    @TargetAggregateIdentifier
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;
}