package net.tayebi.beneficiaryservice.query.web;


import lombok.RequiredArgsConstructor;
import net.tayebi.beneficiaryservice.query.entities.BeneficiaryView;
import net.tayebi.beneficiaryservice.query.queries.GetAllBeneficiariesQuery;
import net.tayebi.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<BeneficiaryView>> all() {
        return queryGateway.query(new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(BeneficiaryView.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<BeneficiaryView> byId(@PathVariable String id) {
        return queryGateway.query(new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(BeneficiaryView.class));
    }
}
