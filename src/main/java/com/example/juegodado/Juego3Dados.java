package com.example.juegodado;


public class Juego3Dados {

    private Dado d1;
    private Dado d2;
    private Dado d3;

    public Juego3Dados() {
        d1 = new Dado();
        d2 = new Dado();
        d3 = new Dado();
    }

    public Dado getD1() {
        return d1;
    }

    public Dado getD2() {
        return d2;
    }

    public Dado getD3() {
        return d3;
    }



    //obteneer los valores
    public void lanzar3Dados() {
        d1.lanzar();
        d2.lanzar();
        d3.lanzar();
    }
    //
    public int suma3Dados() {
        return d1.getCaraActual() + d2.getCaraActual() + d3.getCaraActual();

    }










    /*
    public void jugar() {
        lanzar3Dados();

        System.out.println("Resultados del lanzamiento:");
        System.out.println("Dado 1: " + d1.getCaraActual());
        System.out.println("Dado 2: " + d2.getCaraActual());
        System.out.println("Dado 3: " + d3.getCaraActual());

        System.out.println("La suma de los dados es: " + suma3Dados());

        String resultado = ganador() ? "¡GANASTE!" : "Eres un perdedor.";
        System.out.println(resultado);
    }*/


}