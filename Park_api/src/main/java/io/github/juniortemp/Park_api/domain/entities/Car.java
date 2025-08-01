package io.github.juniortemp.Park_api.domain.entities;

import io.github.juniortemp.Park_api.application.web.dto.request.CarDetails;
import io.github.juniortemp.Park_api.application.web.dto.request.ReturnVehicleDatas;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String placa;
    private String modelo;
    private String cor;

    public Car(ReturnVehicleDatas data){
        this.placa = data.placa();
        this.modelo = data.modelo();
    }
    public Car(CarDetails details){
        this.placa = details.placa();
        this.modelo = details.modelo();
        this.cor = details.cor();
    }
}
