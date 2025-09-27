package com.example.juegodado;
import javafx.scene.control.Alert.AlertType;

import javafx.scene.control.Alert;

import java.util.List;

public class ControlJuego3Dados {

    private Tablero tablero;
    private Juego3Dados juego3Dados;
    private int numeroLanzadas;
    private int numeroRondas;
    private List<Jugador> jugadores;


    public ControlJuego3Dados(Tablero tablero, Juego3Dados juego3Dados,List<Jugador> jugadores) {
        this.tablero= tablero;
        this.juego3Dados= juego3Dados;
        this.numeroLanzadas= 1;
        this.numeroRondas= 1;
        this.jugadores=jugadores;
    }

    public void jugarTurno() {
        int puntosObtenidos = juego3Dados.suma3Dados();

        if (numeroLanzadas == 1) {
            tablero.actualizarPuntosJugador1(puntosObtenidos);
        } else if (numeroLanzadas == 2) {
            tablero.actualizarPuntosJugador2(puntosObtenidos);
        } else if (numeroLanzadas == 3) {
            tablero.actualizarPuntosJugador3(puntosObtenidos);
        } else if (numeroLanzadas == 4) {
            tablero.actualizarPuntosJugador4(puntosObtenidos);
            numeroRondas++;
        }

        numeroLanzadas++;
        //comprobarGanador3Rondas();
        mensajeGanador3Rondas();

    }

    public void mensajeGanador3Rondas(){
        if (numeroLanzadas > 4) {
            numeroLanzadas = 1;
            if(numeroRondas > 3){
                String nombreGanador = comprobarGanador3Rondas();
                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setTitle("Mensaje");
                alert.setHeaderText("Despues de tres rondas");
                alert.setContentText(" El ganador es:" + nombreGanador);
                alert.showAndWait();
            }

        }
    }




    public String comprobarGanador3Rondas() {
        Jugador ganador= null;
        int maxPuntos= -1;


        for (Jugador jugador : jugadores) {
            if (jugador.getPuntos() > maxPuntos) {
                maxPuntos=jugador.getPuntos();
                ganador=jugador;
            }
        }

        if (ganador != null) {
            System.out.println(" Ganador: " + ganador.getNombre() + " con " + ganador.getPuntos() + " puntos ");
            return ganador.getNombre() + " con " + ganador.getPuntos() + " puntos ";
        } else {
            return " Error ";
        }
    }
}