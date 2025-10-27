package org.example;

public class PetEstadoCancelado implements PetEstado {

    private static final PetEstadoCancelado instance = new PetEstadoCancelado();

    private PetEstadoCancelado() {}

    public static PetEstadoCancelado getInstance() {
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
        return "Cancelado";
    }
}

