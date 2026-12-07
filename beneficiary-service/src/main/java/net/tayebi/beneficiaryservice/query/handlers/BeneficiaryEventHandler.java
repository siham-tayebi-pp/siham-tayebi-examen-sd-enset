package net.tayebi.beneficiaryservice.query.handlers;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.tayebi.beneficiaryservice.command.events.BeneficiaryCreatedEvent;
import net.tayebi.beneficiaryservice.query.entities.BeneficiaryView;
import net.tayebi.beneficiaryservice.query.repository.BeneficiaryViewRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class BeneficiaryEventHandler {

    private final net.tayebi.beneficiaryservice.query.repository.BeneficiaryViewRepository repository;

    @EventHandler
    public void on(net.tayebi.beneficiaryservice.command.events.BeneficiaryCreatedEvent event) {
        log.info("Query side : BeneficiaryCreatedEvent reçu");
        repository.save(BeneficiaryView.builder()
                .id(event.getId())
                .firstName(event.getFirstName())
                .lastName(event.getLastName())
                .rib(event.getRib())
                .personType(event.getPersonType())
                .build());
    }
}
