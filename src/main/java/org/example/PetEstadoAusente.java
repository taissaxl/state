package org.example;

public class PetEstadoAusente implements PetEstado {

    private static final PetEstadoAusente instance = new PetEstadoAusente();

    private PetEstadoAusente() {}

    public static PetEstadoAusente getInstance() {
        return instance;
    }

    @Override
    public boolean agendar(Pet pet) {
        pet.setEstado(PetEstadoAgendado.getInstance());
        return true;
    }

    @Override
    public boolean atender(Pet pet) {
        pet.setEstado(PetEstadoEmAtendimento.getInstance());
        return true;
    }

    @Override
    public boolean finalizar(Pet pet) {
        return false;
    }

    @Override
    public boolean cancelar(Pet pet) {
        pet.setEstado(PetEstadoCancelado.getInstance());
        return true;
    }

    @Override
    public boolean ausentar(Pet pet) {
        return false;
    }

    @Override
    public String getEstado() {
        return "Ausente";
    }
}