package io.github.juniortemp.Park_api.application.web.dto.response;

import io.github.juniortemp.Park_api.domain.entities.Car;

import java.time.LocalTime;

public record EstacionamentoDados(Car car, LocalTime entrada, LocalTime saida) {
}
