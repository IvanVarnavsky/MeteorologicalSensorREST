package ru.example.MeteoRESTApp.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class MeasurementDTO {

    @NotNull(message = "Значение температуры воздуха не должно быть пустым")
    @Min(value = -100, message = "Значение должно быть не меньше -100")
    @Max(value = 100, message = "Значение должно быть не больше 100")
    private Float value;

    @NotNull(message = "Значение регистрации дождя не должно быть пустым")
    private Boolean raining;

    @NotNull(message = "Название сенсора не должно быть пустым")
    private SensorDTO sensor;

    public Float getValue() {
        return value;
    }

    public void setValue(Float value) {
        this.value = value;
    }

    public Boolean isRaining() {
        return raining;
    }

    public void setRaining(Boolean raining) {
        this.raining = raining;
    }

    public SensorDTO getSensor() {
        return sensor;
    }

    public void setSensor(SensorDTO sensor) {
        this.sensor = sensor;
    }
}
