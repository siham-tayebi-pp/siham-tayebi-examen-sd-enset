package net.tayebi.transferservice.command.commandes;


import lombok.AllArgsConstructor;
import lombok.Getter;
import net.tayebi.transferservice.enums.TransferStatus;
import net.tayebi.transferservice.enums.TransferType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class ChangeTransferStateCommand {
    @TargetAggregateIdentifier
    private String id;
    private TransferStatus targetStatus;
}
