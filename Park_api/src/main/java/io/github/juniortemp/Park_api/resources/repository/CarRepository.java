package io.github.juniortemp.Park_api.resources.repository;

import io.github.juniortemp.Park_api.domain.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    Optional<Car> findByPlaca(String placa);
}
