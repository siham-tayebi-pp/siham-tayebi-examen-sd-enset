package net.tayebi.transferservice.query.repository;

import net.tayebi.transferservice.query.entities.TransferView;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferViewRepository extends JpaRepository<TransferView, String> {
}
