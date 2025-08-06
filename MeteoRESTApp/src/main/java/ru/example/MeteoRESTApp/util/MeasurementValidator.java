package ru.example.MeteoRESTApp.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import ru.example.MeteoRESTApp.models.Measurement;
import ru.example.MeteoRESTApp.services.SensorsService;

@Component
public class MeasurementValidator implements Validator {

    private final SensorsService sensorsService;

    @Autowired
    public MeasurementValidator(SensorsService sensorsService) {
        this.sensorsService = sensorsService;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return Measurement.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Measurement measurement = (Measurement) target;

        if (measurement.getSensor() == null) {
            return;
        }

        // Проверка существования сенсора с таким названием
        if (sensorsService.findOne(measurement.getSensor().getName()).isEmpty()) {
            errors.rejectValue("name", "", "Зарегистрированного сенсора с таким названием нет!");
        }

    }
}
