package org.example;

public class PetEstadoFinalizado implements PetEstado {

    private static final PetEstadoFinalizado instance = new PetEstadoFinalizado();

    private PetEstadoFinalizado() {}

    public static PetEstadoFinalizado getInstance() {
        return instance;
    }

    @Override
    public boolean agendar(Pet pet) {
        pet.setEstado(PetEstadoAgendado.getInstance());
        return true;
    }

    @Override
    public boolean atender(Pet pet) {
        return false;
    }

    @Override
    public boolean finalizar(Pet pet) {
        return false;
    }

    @Override
    public boolean cancelar(Pet pet) {
        return false;
    }

    @Override
    public boolean ausentar(Pet pet) {
        return false;
    }

    @Override
    public String getEstado() {
        return "Finalizado";
    }
}