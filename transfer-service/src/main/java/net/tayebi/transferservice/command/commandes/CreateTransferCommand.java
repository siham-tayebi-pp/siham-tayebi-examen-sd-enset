package net.tayebi.transferservice.command.commandes;


import lombok.AllArgsConstructor;
import lombok.Getter;
import net.tayebi.transferservice.enums.TransferType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class CreateTransferCommand {
    @TargetAggregateIdentifier
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private double amount;
    private String description;
    private Instant date;
    private TransferType type;
}
