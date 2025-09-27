package com.example.juegodado;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;


public class CentroTablero extends HBox {

    private Juego3Dados juego3Dados;
    private DadoUI dadoUI1;
    private DadoUI dadoUI2;
    private DadoUI dadoUI3;
    private ControlJuego3Dados controlJuego;

    private Button lanzar = new Button("Lanzar");

    public CentroTablero(Juego3Dados juego3Dados, ControlJuego3Dados controlJuego){
        this.juego3Dados= juego3Dados;
        this.controlJuego= controlJuego;

        dadoUI1= new DadoUI();
        dadoUI2= new DadoUI();
        dadoUI3= new DadoUI();

        lanzar.setOnAction(event -> {
            juego3Dados.lanzar3Dados();
            dadoUI1.cambiarEmojis(juego3Dados.getD1().getCaraActual());
            dadoUI2.cambiarEmojis(juego3Dados.getD2().getCaraActual());
            dadoUI3.cambiarEmojis(juego3Dados.getD3().getCaraActual());


            controlJuego.jugarTurno();
        });

        this.setSpacing(20);
        this.setAlignment(Pos.CENTER);
        this.getChildren().addAll(dadoUI1, dadoUI2, dadoUI3, lanzar);
    }
}