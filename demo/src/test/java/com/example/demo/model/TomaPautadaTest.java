package com.example.demo.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDate;
import java.time.LocalTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TomaPautadaTest {

    private TomaPautada tomaPautada;

    @BeforeEach
    public void setUp() {
        tomaPautada = new TomaPautada();
    }

    @Test
    @DisplayName("Comprueba que una toma pautada recien creada no tiene datos")
    public void tomaPautada_Constructor_CamposVacios() {
        // Arrange
        TomaPautada nueva;

        // Act
        nueva = new TomaPautada();

        // Assert
        assertEquals(0L, nueva.getId());
        assertNull(nueva.getPaciente());
        assertNull(nueva.getFarmaco());
        assertNull(nueva.getHoraPautada());
        assertEquals(0, nueva.getCompartimento());
        assertNull(nueva.getDiasSemana());
        assertNull(nueva.getFechaInicio());
        assertNull(nueva.getFechaFin());
    }

    @Test
    @DisplayName("Comprueba que el id, el paciente y el farmaco se obtienen correctamente")
    public void identificacion_getIdPacienteFarmaco_Correcto() {
        // Arrange
        tomaPautada.setId(1L);
        tomaPautada.setPaciente("Carmen Lopez");
        tomaPautada.setFarmaco("Enalapril 10 mg");

        // Act
        long idObtenido = tomaPautada.getId();
        String pacienteObtenido = tomaPautada.getPaciente();
        String farmacoObtenido = tomaPautada.getFarmaco();

        // Assert
        assertEquals(1L, idObtenido);
        assertEquals("Carmen Lopez", pacienteObtenido);
        assertEquals("Enalapril 10 mg", farmacoObtenido);
    }

    @Test
    @DisplayName("Comprueba que la hora, el compartimento y los dias de la toma se obtienen correctamente")
    public void pauta_getHoraCompartimentoDias_Correcto() {
        // Arrange
        LocalTime hora = LocalTime.of(8, 0);
        tomaPautada.setHoraPautada(hora);
        tomaPautada.setCompartimento(3);
        tomaPautada.setDiasSemana("L,M,X,J,V,S,D");

        // Act
        LocalTime horaObtenida = tomaPautada.getHoraPautada();
        int compartimentoObtenido = tomaPautada.getCompartimento();
        String diasObtenidos = tomaPautada.getDiasSemana();

        // Assert
        assertEquals(hora, horaObtenida);
        assertEquals(3, compartimentoObtenido);
        assertEquals("L,M,X,J,V,S,D", diasObtenidos);
    }

    @Test
    @DisplayName("Comprueba que la fecha de inicio y la de fin se obtienen correctamente")
    public void fechas_getFechaInicioFechaFin_Correcto() {
        // Arrange
        LocalDate fechaInicio = LocalDate.of(2026, 12, 1);
        LocalDate fechaFin = LocalDate.of(2026, 12, 31);
        tomaPautada.setFechaInicio(fechaInicio);
        tomaPautada.setFechaFin(fechaFin);

        // Act
        LocalDate inicioObtenido = tomaPautada.getFechaInicio();
        LocalDate finObtenido = tomaPautada.getFechaFin();

        // Assert
        assertEquals(fechaInicio, inicioObtenido);
        assertEquals(fechaFin, finObtenido);
    }

    @Test
    @DisplayName("Comprueba que la fecha de fin puede quedar vacia en un tratamiento cronico")
    public void fechaFin_setFechaFinNull_DevuelveNull() {
        // Arrange
        tomaPautada.setFechaFin(LocalDate.of(2026, 12, 31));

        // Act
        tomaPautada.setFechaFin(null);
        LocalDate fechaObtenida = tomaPautada.getFechaFin();

        // Assert
        assertNull(fechaObtenida);
    }
}
