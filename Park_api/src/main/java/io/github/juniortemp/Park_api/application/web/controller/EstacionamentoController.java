package io.github.juniortemp.Park_api.application.web.controller;

import io.github.juniortemp.Park_api.application.web.dto.request.CarDetails;
import io.github.juniortemp.Park_api.application.web.dto.request.ReturnVehicleDatas;
import io.github.juniortemp.Park_api.domain.entities.Car;
import io.github.juniortemp.Park_api.domain.services.RegistraEntrada;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/estacionamento")
public class EstacionamentoController {

    private final RegistraEntrada service;

    public EstacionamentoController(RegistraEntrada service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ReturnVehicleDatas> registraEntrada(@RequestBody CarDetails car, UriComponentsBuilder uriBuilder){
        var carro = new Car(car);

        var details = service.registerNewCar(carro);
        URI uri = uriBuilder.path("/estacionamento/{id}").buildAndExpand(details.id()).toUri();
        return ResponseEntity.created(uri).body(details);
    }
}
