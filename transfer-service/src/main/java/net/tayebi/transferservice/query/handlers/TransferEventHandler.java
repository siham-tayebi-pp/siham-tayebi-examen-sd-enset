package net.tayebi.transferservice.query.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.tayebi.transferservice.command.events.TransferCreatedEvent;
import net.tayebi.transferservice.command.events.TransferStateChangedEvent;
import net.tayebi.transferservice.enums.TransferStatus;
import net.tayebi.transferservice.query.entities.TransferView;
import net.tayebi.transferservice.query.repository.TransferViewRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class TransferEventHandler {

    private final TransferViewRepository repository;

    @EventHandler
    public void on(TransferCreatedEvent event) {
        log.info("Query side : TransferCreatedEvent reçu");
        repository.save(TransferView.builder()
                .id(event.getId())
                .beneficiaryId(event.getBeneficiaryId())
                .sourceRib(event.getSourceRib())
                .amount(event.getAmount())
                .description(event.getDescription())
                .date(event.getDate())
                .type(event.getType())
                .status(TransferStatus.PENDING)
                .build());
    }

    @EventHandler
    public void on(TransferStateChangedEvent event) {
        log.info("Query side : TransferStateChangedEvent reçu");
        TransferView view = repository.findById(event.getId())
                .orElseThrow(() -> new IllegalStateException("Virement absent de la base de lecture"));
        view.setStatus(event.getNewStatus());
        repository.save(view);
    }
}