package com.example.demo.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TomaPautadaService {

    @Autowired
    RepositoryTomaPautada repositoryTomaPautada;

    public List<TomaPautada> getAllTomasPautadas(){
        return repositoryTomaPautada.findAll();
    }

    public TomaPautada getTomaPautada(Long id){
        return repositoryTomaPautada.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("TomaPautada not found: " + id));
    }

    public TomaPautada addTomaPautada(TomaPautada t){
        return repositoryTomaPautada.save(t);
    }

    public TomaPautada updateTomaPautada(TomaPautada t){
        TomaPautada toma = getTomaPautada(t.getId());
        toma.setPaciente(t.getPaciente());
        toma.setFarmaco(t.getFarmaco());
        toma.setHoraPautada(t.getHoraPautada());
        toma.setCompartimento(t.getCompartimento());
        toma.setDiasSemana(t.getDiasSemana());
        toma.setFechaInicio(t.getFechaInicio());
        toma.setFechaFin(t.getFechaFin());
        return repositoryTomaPautada.save(toma);
    }

    public void removeTomaPautada(TomaPautada t){
        if (!repositoryTomaPautada.existsById(t.getId())) {
            throw new IllegalArgumentException("TomaPautada not found: " + t.getId());
        }
        repositoryTomaPautada.delete(t);
    }

    public void removeTomaPautadaID(Long id){
        if (!repositoryTomaPautada.existsById(id)) {
            throw new IllegalArgumentException("TomaPautada not found: " + id);
        }
        repositoryTomaPautada.deleteById(id);
    }
}
