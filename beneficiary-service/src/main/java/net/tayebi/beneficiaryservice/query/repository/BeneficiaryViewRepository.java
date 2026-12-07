package net.tayebi.beneficiaryservice.query.repository;


import net.tayebi.beneficiaryservice.query.entities.BeneficiaryView;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryViewRepository extends JpaRepository<BeneficiaryView, String> {
}
