package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.TomaPautada;
import com.example.demo.model.TomaPautadaService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
public class TomaPautadaController {

    @Autowired
    private TomaPautadaService tomaPautadaService;

    @GetMapping("/tomasPautadas")
    public List<TomaPautada> getTomasPautadas(){
        return tomaPautadaService.getAllTomasPautadas();
    }

    @GetMapping("/tomaPautada/{id}")
    public TomaPautada getTomaPautada(@PathVariable("id") Long id) {
        return tomaPautadaService.getTomaPautada(id);
    }

    @PostMapping(value = "/tomaPautada", consumes = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<?> saveTomaPautada(@RequestBody TomaPautada tomaPautada) {
        try{
            tomaPautadaService.addTomaPautada(tomaPautada);
            return ResponseEntity.ok().body("Una nueva toma pautada se ha anyadido");
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body("Error al anyadir la toma pautada");
        }
    }

    @PostMapping(value = "/tomaPautada", consumes = {MediaType.APPLICATION_FORM_URLENCODED_VALUE})
    public ResponseEntity<?> saveHTML(@ModelAttribute("tomaPautada") TomaPautada tomaPautada, HttpServletResponse response) {
        try{
            tomaPautadaService.addTomaPautada(tomaPautada);
            response.sendRedirect("/listTomaPautada");
            return ResponseEntity.ok().body("Una nueva toma pautada se ha anyadido");
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body("Error al anyadir la toma pautada: " + e.getMessage());
        }
    }

    @PutMapping(value = "/tomaPautada", consumes = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<?> updateTomaPautada(@RequestBody TomaPautada tomaPautada) {
        try{
            tomaPautadaService.updateTomaPautada(tomaPautada);
            return ResponseEntity.ok().body("La toma pautada se ha actualizado");
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body("Error al actualizar la toma pautada");
        }
    }

    @PutMapping(value = "/tomaPautada", consumes = {MediaType.APPLICATION_FORM_URLENCODED_VALUE})
    public ResponseEntity<?> updateHTML(@ModelAttribute("tomaPautada") TomaPautada tomaPautada, HttpServletResponse response) {
        try{
            tomaPautadaService.updateTomaPautada(tomaPautada);
            response.sendRedirect("/listTomaPautada");
            return ResponseEntity.ok().body("La toma pautada se ha actualizado");
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body("Error al actualizar la toma pautada: " + e.getMessage());
        }
    }

    @DeleteMapping("/tomaPautada")
    public ResponseEntity<?> deleteTomaPautada(@RequestBody TomaPautada tomaPautada){
        try{
            tomaPautadaService.removeTomaPautada(tomaPautada);
            return ResponseEntity.ok().body("La toma pautada se ha eliminado");
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body("Error al eliminar la toma pautada");
        }
    }

    @DeleteMapping("/tomaPautada/{id}")
    public ResponseEntity<?> deleteTomaPautada(@PathVariable("id") Long id) {
        try{
            tomaPautadaService.removeTomaPautadaID(id);
            return ResponseEntity.ok().body("La toma pautada se ha eliminado");
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body("Error al eliminar la toma pautada");
        }
    }

    @DeleteMapping(value = "/tomaPautada/{id}", consumes = {MediaType.APPLICATION_FORM_URLENCODED_VALUE})
    public ResponseEntity<?> deleteHTML(@PathVariable("id") Long id, HttpServletResponse response) {
        try{
            tomaPautadaService.removeTomaPautadaID(id);
            response.sendRedirect("/listTomaPautada");
            return ResponseEntity.ok().body("La toma pautada se ha eliminado");
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body("Error al eliminar la toma pautada: " + e.getMessage());
        }
    }
}
