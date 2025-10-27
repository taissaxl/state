package org.example;

public class PetEstadoEmAtendimento implements PetEstado {

    private static final PetEstadoEmAtendimento instance = new PetEstadoEmAtendimento();

    private PetEstadoEmAtendimento() {}

    public static PetEstadoEmAtendimento getInstance() {
        return instance;
    }

    @Override
    public boolean agendar(Pet pet) {
        return false;
    }

    @Override
    public boolean atender(Pet pet) {
        return false;
    }

    @Override
    public boolean finalizar(Pet pet) {
        pet.setEstado(PetEstadoFinalizado.getInstance());
        return true;
    }

    @Override
    public boolean cancelar(Pet pet) {
        pet.setEstado(PetEstadoCancelado.getInstance());
        return true;
    }

    @Override
    public boolean ausentar(Pet pet) {
        pet.setEstado(PetEstadoAusente.getInstance());
        return true;
    }

    @Override
    public String getEstado() {
        return "Em Atendimento";
    }
}