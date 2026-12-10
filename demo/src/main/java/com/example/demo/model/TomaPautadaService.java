package com.example.demo.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TomaPautadaService {

    @Autowired
    RepositoryTomaPautada repositoryTomaPautada;

    public List<TomaPautada> getAllTomasPautadas(){
        return repositoryTomaPautada.findAll();
    }

    public TomaPautada getTomaPautada(Long id){
        return repositoryTomaPautada.getReferenceById(id);
    }

    public TomaPautada addTomaPautada(TomaPautada t){
        return repositoryTomaPautada.saveAndFlush(t);
    }

    public void updateTomaPautada(TomaPautada t){
        TomaPautada toma = repositoryTomaPautada.getReferenceById(t.getId());
        toma.setPaciente(t.getPaciente());
        toma.setFarmaco(t.getFarmaco());
        toma.setHoraPautada(t.getHoraPautada());
        toma.setCompartimento(t.getCompartimento());
        toma.setDiasSemana(t.getDiasSemana());
        toma.setFechaInicio(t.getFechaInicio());
        toma.setFechaFin(t.getFechaFin());
        repositoryTomaPautada.save(toma);
    }

    public void removeTomaPautada(TomaPautada t){
        repositoryTomaPautada.delete(t);
    }

    public void removeTomaPautadaID(Long id){
        repositoryTomaPautada.deleteById(id);
    }
}
