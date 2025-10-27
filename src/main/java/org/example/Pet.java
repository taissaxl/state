package org.example;

import org.example.PetEstado;

public class Pet {

    private String nome;
    private PetEstado estado;

    public Pet(String nome) {
        this.nome = nome;
        this.estado = PetEstadoAgendado.getInstance();
    }

    public void setEstado(PetEstado estado) {
        this.estado = estado;
    }

    public boolean agendar() {
        return estado.agendar(this);
    }

    public boolean atender() {
        return estado.atender(this);
    }

    public boolean finalizar() {
        return estado.finalizar(this);
    }

    public boolean cancelar() {
        return estado.cancelar(this);
    }

    public boolean ausentar() {
        return estado.ausentar(this);
    }

    public String getNomeEstado() {
        return estado.getEstado();
    }

    public PetEstado getEstado() {
        return estado;
    }
}
