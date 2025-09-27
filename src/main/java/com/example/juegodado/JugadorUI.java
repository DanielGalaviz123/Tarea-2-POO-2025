package com.example.juegodado;

import javafx.scene.layout.VBox;
import javafx.scene.control.Label;

public class JugadorUI extends VBox {

    private Juego3Dados sumadEDADOS;
    private Jugador jugador;
    private Label nombreLabel;
    private Label puntosLabel;
    private Label totalVictorias;


    public JugadorUI(Jugador jugador){
        this.jugador = jugador;

        nombreLabel = new Label();
        puntosLabel = new Label();
        totalVictorias = new Label();

        nombreLabel.setText(jugador.getNombre());
        puntosLabel.setText(jugador.getPuntos() + "");
        totalVictorias.setText(jugador.getVictorias() + "");


        this.setSpacing(5);
        this.setStyle("-fx-alignment: center; -fx-padding: 10; -fx-border-color: lightgray; " + "-fx-border-width: 1; -fx-background-color: #FF9933");

        nombreLabel.setStyle("-fx-font-size: 16px;-fx-font-weight: bold; ");
        puntosLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: #333;");
        Label numeroDeVictorias = new Label("Numero de Victorias");
        numeroDeVictorias.setStyle("-fx-font-size: 16px;-fx-font-weight: bold; ");
        totalVictorias.setStyle("-fx-font-size: 24px; -fx-text-fill: #333;");

        this.getChildren().addAll(nombreLabel, puntosLabel,totalVictorias,numeroDeVictorias);
    }
    public void addPuntos(int puntos){
        int suma = jugador.getPuntos() + puntos;
        jugador.setPuntos(suma);
        puntosLabel.setText(suma + "");
    }
}