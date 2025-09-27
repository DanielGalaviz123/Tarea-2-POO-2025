package com.example.juegodado;



public class Dado {

    private int numCaras;
    private int valorActual;

    public Dado() {
        this.numCaras=6;
    }

    public Dado( int cantidadCaras ) {
        this.numCaras=cantidadCaras;
    }

    public int getCaraActual() {
        return valorActual;
    }

    public int lanzar() {
        valorActual=(int) (Math.random() * numCaras)+1;
        return valorActual;
    }

    public int getCaras() {
        return numCaras;
    }

    @Override
    public String toString() {
        return ("Dado: " + valorActual);
    }
}
