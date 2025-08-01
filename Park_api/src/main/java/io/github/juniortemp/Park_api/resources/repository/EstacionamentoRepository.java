package io.github.juniortemp.Park_api.resources.repository;

import io.github.juniortemp.Park_api.domain.entities.Car;
import io.github.juniortemp.Park_api.domain.entities.Estacionamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EstacionamentoRepository extends JpaRepository<Estacionamento, Long> {
    boolean existsByCarAndSaidaIsNull(Car car);
}
