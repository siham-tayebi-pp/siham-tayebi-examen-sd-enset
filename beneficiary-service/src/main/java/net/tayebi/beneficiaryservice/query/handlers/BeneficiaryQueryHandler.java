package net.tayebi.beneficiaryservice.query.handlers;


import lombok.RequiredArgsConstructor;
import net.tayebi.beneficiaryservice.query.entities.BeneficiaryView;
import net.tayebi.beneficiaryservice.query.queries.GetAllBeneficiariesQuery;
import net.tayebi.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import net.tayebi.beneficiaryservice.query.repository.BeneficiaryViewRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BeneficiaryQueryHandler {
    @Autowired
    private  BeneficiaryViewRepository repository;

    @QueryHandler
    public List<BeneficiaryView> handle(GetAllBeneficiariesQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public BeneficiaryView handle(GetBeneficiaryByIdQuery query) {
        return repository.findById(query.getId())
                .orElseThrow(() -> new IllegalArgumentException("Bénéficiaire introuvable : " + query.getId()));
    }
}
