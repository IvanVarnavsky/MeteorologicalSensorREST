package ru.example.MeteoRESTApp.dto;

import java.util.List;

public class MeasurementsList {
    private List<MeasurementDTO> measurements;

    public MeasurementsList(List<MeasurementDTO> measurements) {
        this.measurements = measurements;
    }

    public List<MeasurementDTO> getMeasurements() {
        return measurements;
    }

    public void setMeasurements(List<MeasurementDTO> measurements) {
        this.measurements = measurements;
    }
}
