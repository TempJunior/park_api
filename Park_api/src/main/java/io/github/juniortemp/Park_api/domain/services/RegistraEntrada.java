package io.github.juniortemp.Park_api.domain.services;

import io.github.juniortemp.Park_api.application.web.dto.request.ReturnVehicleDatas;
import io.github.juniortemp.Park_api.domain.entities.Car;
import io.github.juniortemp.Park_api.domain.entities.Estacionamento;
import io.github.juniortemp.Park_api.resources.repository.CarRepository;
import io.github.juniortemp.Park_api.resources.repository.EstacionamentoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;

@Service
public class RegistraEntrada {

    @Autowired
    private CarRepository carRepository;
    @Autowired
    private EstacionamentoRepository estacionamentoRepository;


    @Transactional
    public ReturnVehicleDatas registerNewCar(Car car){

        carRepository.save(car);
        var registro = new Estacionamento();
        registro.setCar(car);
        registro.setEntrada(LocalTime.now());
        registro.setSaida(null);
        estacionamentoRepository.save(registro);

        return new ReturnVehicleDatas(car.getId(),car.getPlaca(),car.getModelo());
    }


}
