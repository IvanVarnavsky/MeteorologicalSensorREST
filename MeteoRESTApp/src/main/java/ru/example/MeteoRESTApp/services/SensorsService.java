package ru.example.MeteoRESTApp.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.example.MeteoRESTApp.models.Sensor;
import ru.example.MeteoRESTApp.repositories.SensorsRepository;

import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class SensorsService {

    private final SensorsRepository sensorsRepository;

    @Autowired
    public SensorsService(SensorsRepository sensorsRepository) {
        this.sensorsRepository = sensorsRepository;
    }

    // Для валидации уникальности названия сенсора
    public Optional<Sensor> findOne(String name) {
        return sensorsRepository.findByName(name);
    }

    @Transactional
    public void register(Sensor sensor) {
        sensorsRepository.save(sensor);
    }
}
