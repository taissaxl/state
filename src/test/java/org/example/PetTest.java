package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PetTest {

    @Test
    void deveIniciarAgendado() {
        Pet pet = new Pet("Luna");
        assertEquals("Agendado", pet.getNomeEstado());
    }

    @Test
    void deveIrParaEmAtendimento() {
        Pet pet = new Pet("Rex");
        assertTrue(pet.atender());
        assertEquals("Em Atendimento", pet.getNomeEstado());
    }

    @Test
    void deveFinalizar() {
        Pet pet = new Pet("Bolt");
        pet.atender();
        assertTrue(pet.finalizar());
        assertEquals("Finalizado", pet.getNomeEstado());
    }

    @Test
    void deveCancelar() {
        Pet pet = new Pet("Mel");
        assertTrue(pet.cancelar());
        assertEquals("Cancelado", pet.getNomeEstado());
    }

    @Test
    void deveMarcarAusente() {
        Pet pet = new Pet("Nina");
        assertTrue(pet.ausentar());
        assertEquals("Ausente", pet.getNomeEstado());
    }
}
