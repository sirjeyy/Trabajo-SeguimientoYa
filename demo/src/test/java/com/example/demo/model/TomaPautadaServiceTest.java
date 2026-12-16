package com.example.demo.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class TomaPautadaServiceTest {

    @Mock
    RepositoryTomaPautada repositoryTomaPautada;

    @InjectMocks
    private TomaPautadaService tomaPautadaService;

    private TomaPautada crearToma(long id, String farmaco, LocalTime hora) {
        TomaPautada toma = new TomaPautada();
        toma.setId(id);
        toma.setPaciente("Carmen Lopez");
        toma.setFarmaco(farmaco);
        toma.setHoraPautada(hora);
        toma.setCompartimento(1);
        toma.setDiasSemana("L,M,X,J,V,S,D");
        toma.setFechaInicio(LocalDate.of(2026, 12, 1));
        return toma;
    }

    @Test
    @DisplayName("Comprueba que se obtienen todas las tomas pautadas guardadas")
    public void getAllTomasPautadas_VariasTomas_DevuelveTodas() {
        // Arrange
        TomaPautada toma1 = crearToma(1L, "Enalapril 10 mg", LocalTime.of(8, 0));
        TomaPautada toma2 = crearToma(2L, "Metformina 850 mg", LocalTime.of(14, 0));
        when(repositoryTomaPautada.findAll()).thenReturn(Arrays.asList(toma1, toma2));

        // Act
        List<TomaPautada> resultado = tomaPautadaService.getAllTomasPautadas();

        // Assert
        assertEquals(2, resultado.size());
        assertEquals(toma1, resultado.get(0));
        assertEquals(toma2, resultado.get(1));
        verify(repositoryTomaPautada).findAll();
    }

    @Test
    @DisplayName("Comprueba que se puede añadir una toma pautada nueva")
    public void addTomaPautada_TomaNueva_DevuelveTomaGuardada() {
        // Arrange
        TomaPautada toma = crearToma(1L, "Enalapril 10 mg", LocalTime.of(8, 0));
        when(repositoryTomaPautada.save(toma)).thenReturn(toma);

        // Act
        TomaPautada resultado = tomaPautadaService.addTomaPautada(toma);

        // Assert
        assertEquals(toma, resultado);
        assertEquals("Enalapril 10 mg", resultado.getFarmaco());
        verify(repositoryTomaPautada).save(toma);
    }

    @Test
    @DisplayName("Comprueba que al actualizar una toma pautada existente se copian todos sus datos nuevos")
    public void updateTomaPautada_TomaExistente_ActualizaTodosLosCampos() {
        // Arrange
        TomaPautada guardada = crearToma(1L, "Enalapril 10 mg", LocalTime.of(8, 0));
        TomaPautada cambios = crearToma(1L, "Enalapril 20 mg", LocalTime.of(9, 30));
        cambios.setPaciente("Carmen Lopez Ruiz");
        cambios.setCompartimento(2);
        cambios.setDiasSemana("L,X,V");
        cambios.setFechaInicio(LocalDate.of(2026, 12, 15));
        cambios.setFechaFin(LocalDate.of(2027, 1, 15));
        when(repositoryTomaPautada.findById(1L)).thenReturn(Optional.of(guardada));
        when(repositoryTomaPautada.save(guardada)).thenReturn(guardada);

        // Act
        TomaPautada resultado = tomaPautadaService.updateTomaPautada(cambios);

        // Assert
        assertSame(guardada, resultado);
        assertEquals("Carmen Lopez Ruiz", resultado.getPaciente());
        assertEquals("Enalapril 20 mg", resultado.getFarmaco());
        assertEquals(LocalTime.of(9, 30), resultado.getHoraPautada());
        assertEquals(2, resultado.getCompartimento());
        assertEquals("L,X,V", resultado.getDiasSemana());
        assertEquals(LocalDate.of(2026, 12, 15), resultado.getFechaInicio());
        assertEquals(LocalDate.of(2027, 1, 15), resultado.getFechaFin());
        verify(repositoryTomaPautada).findById(1L);
        verify(repositoryTomaPautada).save(guardada);
    }

    @Test
    @DisplayName("Comprueba que no se puede actualizar una toma pautada que no existe")
    public void updateTomaPautada_TomaNoExistente_LanzaExcepcion() {
        // Arrange
        TomaPautada cambios = crearToma(99L, "Enalapril 20 mg", LocalTime.of(9, 30));
        when(repositoryTomaPautada.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            tomaPautadaService.updateTomaPautada(cambios);
        });
        verify(repositoryTomaPautada).findById(99L);
        verify(repositoryTomaPautada, never()).save(any(TomaPautada.class));
    }

    @Test
    @DisplayName("Comprueba que no se puede eliminar por id una toma pautada que no existe")
    public void removeTomaPautadaID_IdNoExistente_LanzaExcepcion() {
        // Arrange
        Long id = 99L;
        when(repositoryTomaPautada.existsById(id)).thenReturn(false);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            tomaPautadaService.removeTomaPautadaID(id);
        });
        verify(repositoryTomaPautada).existsById(id);
        verify(repositoryTomaPautada, never()).deleteById(id);
    }

    @Test
    @DisplayName("Comprueba que se puede eliminar una toma pautada existente a traves del objeto")
    public void removeTomaPautada_TomaExistente_TomaEliminada() {
        // Arrange
        TomaPautada toma = crearToma(1L, "Enalapril 10 mg", LocalTime.of(8, 0));
        when(repositoryTomaPautada.existsById(1L)).thenReturn(true);

        // Act
        tomaPautadaService.removeTomaPautada(toma);

        // Assert
        verify(repositoryTomaPautada).existsById(1L);
        verify(repositoryTomaPautada).delete(toma);
    }

    @Test
    @DisplayName("Comprueba que no se puede eliminar a traves del objeto una toma pautada que no existe")
    public void removeTomaPautada_TomaNoExistente_LanzaExcepcion() {
        // Arrange
        TomaPautada toma = crearToma(99L, "Enalapril 10 mg", LocalTime.of(8, 0));
        when(repositoryTomaPautada.existsById(99L)).thenReturn(false);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            tomaPautadaService.removeTomaPautada(toma);
        });
        verify(repositoryTomaPautada).existsById(99L);
        verify(repositoryTomaPautada, never()).delete(toma);
    }

    @Test
    @DisplayName("Comprueba que se puede eliminar una toma pautada existente por su id")
    public void removeTomaPautadaID_IdExistente_TomaEliminada() {
        // Arrange
        Long id = 1L;
        when(repositoryTomaPautada.existsById(id)).thenReturn(true);

        // Act
        tomaPautadaService.removeTomaPautadaID(id);

        // Assert
        verify(repositoryTomaPautada).existsById(id);
        verify(repositoryTomaPautada).deleteById(id);
    }
}
