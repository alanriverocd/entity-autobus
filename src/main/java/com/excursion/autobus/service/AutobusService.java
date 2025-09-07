package com.excursion.autobus.service;

import com.excursion.autobus.model.Autobus;
import com.excursion.autobus.repository.AutobusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutobusService {

    @Autowired
    private AutobusRepository repo;

    public List<Autobus> listar() {
        return repo.findAll();
    }

    public Autobus obtener(Long id) {
        return repo.findById(id);
    }

    public void guardar(Autobus a) {
        repo.save(a);
    }

    public void actualizar(Autobus a) {
        repo.update(a);
    }

    public void eliminar(Long id) {
        repo.delete(id);
    }
}