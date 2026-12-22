package cl.ufro.isoft.parking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ParkingFeeCalculatorTest {
    private ParkingFeeCalculator cobro;

    @BeforeEach
    void setup(){
    }

    //===================PRUEBA DE LA REGLAS==================================
    @DisplayName("Sin convenio")
    @Test
    void validarCobroSinConvenio(){
        ParkingFeeCalculator auto = null;
        auto.calculate(45,"CAR",false);
        assertTrue(auto);
    }

    @DisplayName("Tiempo gratis")
    @Test
    void validarTiempogratis(){
        cobro.calculate(15,"MOTORCYCLE",false);

    }

    @DisplayName("Cobro por hora")
    void validdarCobroPorHora(){

    }

    @DisplayName("Tope Diario")
    void validarTopeDiario(){

    }

    @DisplayName("Fin se semana")
    void validarCobroFinDeSemana(){

    }

}
