package com.example.juegodado;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import java.io.IOException;

import java.util.ArrayList;
import java.util.List;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        double screenWidth= screenBounds.getWidth();
        double screenHeight= screenBounds.getHeight();

        Scene scene = new Scene(crearTablero(), screenWidth, screenHeight);
        stage.setTitle("Juego de los tres dados");
        stage.setScene(scene);
        stage.show();
    }

    private BorderPane crearTablero(){
        Jugador j1 =new Jugador("Diego");
        Jugador j2 =new Jugador("Cesar");
        Jugador j3 = new Jugador("Bryan y victor");
        Jugador j4 = new Jugador("Oscar");
        Juego3Dados juego3Dados =new Juego3Dados();

        List<Jugador> jugadores = new ArrayList<>();
        jugadores.add(j1);
        jugadores.add(j2);
        jugadores.add(j3);
        jugadores.add(j4);

        Tablero tablero= new Tablero(j1, j2, j3, j4);

        //pasandole el tablero y los dados
        ControlJuego3Dados controlJuego= new ControlJuego3Dados(tablero, juego3Dados, jugadores);

        //pasandole los dados y el controlador del juego
        CentroTablero centroTablero= new CentroTablero(juego3Dados, controlJuego);

        //  conectar el centroTablero al Tablero
        tablero.setCenter(centroTablero);

        return tablero;
    }
}