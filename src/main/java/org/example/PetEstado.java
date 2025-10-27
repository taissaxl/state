package org.example;

public interface PetEstado {

    boolean agendar(Pet pet);
    boolean atender(Pet pet);
    boolean finalizar(Pet pet);
    boolean cancelar(Pet pet);
    boolean ausentar(Pet pet);
    String getEstado();
}
