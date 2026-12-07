package net.tayebi.transferservice.command.events;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.tayebi.transferservice.enums.TransferStatus;
import net.tayebi.transferservice.enums.TransferType;

import java.time.Instant;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransferStateChangedEvent {
    private String id;
    private TransferStatus previousStatus;
    private TransferStatus newStatus;
}
