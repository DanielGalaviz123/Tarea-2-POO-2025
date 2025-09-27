package com.example.juegodado;

import javafx.scene.layout.BorderPane;
import javafx.geometry.Pos;

public class Tablero extends BorderPane {

    private JugadorUI ui1;
    private JugadorUI ui2;
    private JugadorUI ui3;
    private JugadorUI ui4;
    private Juego3Dados juego3Dados;
    private CentroTablero centroTablero;

    public Tablero(Jugador j1, Jugador j2, Jugador j3, Jugador j4){
        //this.juego3Dados = juego3Dados;

        ui1 = new JugadorUI(j1);
        ui2 = new JugadorUI(j2);
        ui3 = new JugadorUI(j3);
        ui4 = new JugadorUI(j4);
        //centroTablero = new CentroTablero(juego3Dados, this );//


        this.setTop(ui1);
        this.setBottom(ui2);
        this.setRight(ui3);
        this.setLeft(ui4);

        this.setCenter(centroTablero);
    }

    //
    public void actualizarPuntosJugador1(int puntos){
        ui1.addPuntos(puntos);
    }

    public void actualizarPuntosJugador2(int puntos){
        ui2.addPuntos(puntos);
    }

    public void actualizarPuntosJugador3(int puntos){
        ui3.addPuntos(puntos);
    }

    public void actualizarPuntosJugador4(int puntos){
        ui4.addPuntos(puntos);
    }







    public JugadorUI getUi4() {
        return ui4;
    }

    public JugadorUI getUi1() {
        return ui1;
    }

    public JugadorUI getUi2() {
        return ui2;
    }

    public JugadorUI getUi3() {
        return ui3;
    }
}