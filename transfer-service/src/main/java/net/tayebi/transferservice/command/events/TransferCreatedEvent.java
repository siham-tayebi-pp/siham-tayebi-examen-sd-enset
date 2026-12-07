package net.tayebi.transferservice.command.events;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.tayebi.transferservice.enums.TransferType;

import java.time.Instant;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransferCreatedEvent {
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private double amount;
    private String description;
    private Instant date;
    private TransferType type;
}
