package org.example;

public class PetEstadoAgendado implements PetEstado {

    private static final PetEstadoAgendado instance = new PetEstadoAgendado();

    private PetEstadoAgendado() {}

    public static PetEstadoAgendado getInstance() {
        return instance;
    }

    @Override
    public boolean agendar(Pet pet) {
        return false;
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
        pet.setEstado(PetEstadoAusente.getInstance());
        return true;
    }

    @Override
    public String getEstado() {
        return "Agendado";
    }
}