package com.dlopez.tarea11f;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Random;

public class Tarea11 extends Application {
    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        stage.setTitle("Tarea11. Tarea final UT1");
        VBox root= new VBox();
        root.setAlignment(Pos.CENTER);
        scene= new Scene(root, 340,220);

        Label menu= new Label("Menú");
        menu.setFont(new Font(18));
        Label texto= new Label("¿Qué quieres jugar? (Haga click en su título)");
        Button contador= new Button("Contador de clicks");
        Button calculadora= new Button("Calculadora");
        Button piedraPapelTijera= new Button("Piedra papel o tijera");
        Button quizPreguntas= new Button("Quiz de cinco preguntas");

        Button[] buttons= {contador, calculadora, piedraPapelTijera, quizPreguntas};
        for (Button b: buttons){
            b.setPrefSize(145,35);
        }

        HBox superiorButtons= new HBox(10);
        superiorButtons.getChildren().addAll(contador,calculadora);
        HBox inferiorButtons= new HBox(10);
        inferiorButtons.getChildren().addAll(piedraPapelTijera,quizPreguntas);

        superiorButtons.setAlignment(Pos.CENTER);
        inferiorButtons.setAlignment(Pos.CENTER);

        root.getChildren().addAll(menu,texto,superiorButtons,inferiorButtons);

        VBox.setMargin(superiorButtons, new Insets(10, 0, 0, 0));
        VBox.setMargin(inferiorButtons, new Insets(10, 0, 0, 0));

        Scene sceneContador= crearEscenaContador(stage, scene);
        contador.setOnAction(e -> stage.setScene(sceneContador));

        Scene sceneCalculadora= crearEscenaCalculadora(stage, scene);
        calculadora.setOnAction(e-> stage.setScene(sceneCalculadora));

        Scene scenePPT= crearEscenaPPT(stage,scene);
        piedraPapelTijera.setOnAction(e->stage.setScene(scenePPT));

        Scene sceneQuiz= crearEscenaQuiz(stage,scene);
        quizPreguntas.setOnAction(e->stage.setScene(sceneQuiz));

        stage.setScene(scene);
        stage.show();
    }

    private Scene crearEscenaContador(Stage stage, Scene sceneMenu) {
        final int[] clicks = {0};
        Label lblContador = new Label("Clicks: 0");
        Button btnClick = new Button("¡Púlsame!");
        Button btnVolver = new Button("Volver al menú");

        Pane zonaJuego = new Pane();
        zonaJuego.setPrefSize(320, 140);
        btnClick.setLayoutX(120);
        btnClick.setLayoutY(50);
        zonaJuego.getChildren().add(btnClick);

        Random random = new Random();
        btnClick.setOnAction(e -> {
            clicks[0]++;
            lblContador.setText("Clicks: " + clicks[0]);
            double maxX = Math.max(0, zonaJuego.getPrefWidth() - btnClick.getWidth());
            double maxY = Math.max(0, zonaJuego.getPrefHeight() - btnClick.getHeight());
            btnClick.setLayoutX(random.nextInt((int) Math.max(1, maxX)));
            btnClick.setLayoutY(random.nextInt((int) Math.max(1, maxY)));
        });

        btnVolver.setOnAction(e -> stage.setScene(sceneMenu));

        VBox root = new VBox(10, lblContador, zonaJuego, btnVolver);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(15));
        return new Scene(root, 360, 260);
    }

    private Scene crearEscenaCalculadora(Stage stage, Scene sceneMenu){
        TextField txtNum1 = new TextField();
        txtNum1.setPromptText("Número 1");
        TextField txtNum2 = new TextField();
        txtNum2.setPromptText("Número 2");

        Button btnSumar = new Button("+");
        Button btnRestar = new Button("-");
        Button btnMult = new Button("x");
        Button btnDiv = new Button("/");
        Label lblResultado = new Label("Resultado: ");
        Button btnVolver = new Button("Volver al menú");

        HBox filaOps = new HBox(10, btnSumar, btnRestar, btnMult, btnDiv);
        filaOps.setAlignment(Pos.CENTER);

        GridPane campos = new GridPane();
        campos.setHgap(8);
        campos.setVgap(8);
        campos.setAlignment(Pos.CENTER);
        campos.add(new Label("N1:"), 0, 0);
        campos.add(txtNum1, 1, 0);
        campos.add(new Label("N2:"), 0, 1);
        campos.add(txtNum2, 1, 1);

        btnSumar.setOnAction(e -> operar(txtNum1, txtNum2, lblResultado, "+"));
        btnRestar.setOnAction(e -> operar(txtNum1, txtNum2, lblResultado, "-"));
        btnMult.setOnAction(e -> operar(txtNum1, txtNum2, lblResultado, "x"));
        btnDiv.setOnAction(e -> operar(txtNum1, txtNum2, lblResultado, "/"));
        btnVolver.setOnAction(e -> stage.setScene(sceneMenu));

        VBox root = new VBox(12, campos, filaOps, lblResultado, btnVolver);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(15));
        return new Scene(root, 360, 260);
    }

    private void operar(TextField t1, TextField t2, Label lblRes, String op) {
        try {
            double n1 = Double.parseDouble(t1.getText().trim());
            double n2 = Double.parseDouble(t2.getText().trim());
            double res;
            switch (op) {
                case "+" -> res = n1 + n2;
                case "-" -> res = n1 - n2;
                case "x" -> res = n1 * n2;
                case "/" -> {
                    if (n2 == 0) {
                        lblRes.setText("No se puede dividir entre 0");
                        return;
                    }
                    res = n1 / n2;
                }
                default -> res = 0;
            }
            lblRes.setText("Resultado: " + res);
        } catch (NumberFormatException ex) {
            lblRes.setText("Introduce dos números válidos");
        }
    }

    private Scene crearEscenaPPT(Stage stage, Scene sceneMenu) {
        String[] opciones = {"Piedra", "Papel", "Tijera"};
        Random random = new Random();

        Label lblCpu = new Label("CPU: -");
        Label lblResultado = new Label("Elige una opción");

        Button btnPiedra = new Button("Piedra");
        Button btnPapel = new Button("Papel");
        Button btnTijera = new Button("Tijera");
        Button btnVolver = new Button("Volver al menú");

        HBox filaBotones = new HBox(10, btnPiedra, btnPapel, btnTijera);
        filaBotones.setAlignment(Pos.CENTER);

        for (Button b : new Button[]{btnPiedra, btnPapel, btnTijera}) {
            b.setOnAction(e -> {
                String jugador = b.getText();
                String cpu = opciones[random.nextInt(opciones.length)];
                lblCpu.setText("CPU eligió: " + cpu);

                if (jugador.equals(cpu)) {
                    lblResultado.setText("Empate");
                } else if ((jugador.equals("Piedra") && cpu.equals("Tijera"))
                        || (jugador.equals("Papel") && cpu.equals("Piedra"))
                        || (jugador.equals("Tijera") && cpu.equals("Papel"))) {
                    lblResultado.setText("¡Has ganado!");
                } else {
                    lblResultado.setText("Has perdido");
                }
            });
        }

        btnVolver.setOnAction(e -> stage.setScene(sceneMenu));

        VBox root = new VBox(12, filaBotones, lblCpu, lblResultado, btnVolver);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(15));
        return new Scene(root, 360, 260);
    }

    private Scene crearEscenaQuiz(Stage stage, Scene sceneMenu) {
        String[] preguntas = {
                "1. ¿Cuál es la capital de Bélgica?",
                "2. ¿En que año Cristobal Colón descubrió América?",
                "3. ¿Que módulo es este?(nombre completo)",
                "4. ¿Qué método asigna la acción de un botón?",
                "5. ¿2+2?"
        };
        String[] respuestasCorrectas = {"Bruselas", "1492", "Desarrollo de Interfaces", "setOnAction", "4"};

        final int[] indice = {0};
        final int[] aciertos = {0};

        Label lblPregunta = new Label(preguntas[0]);
        TextField txtRespuesta = new TextField();
        txtRespuesta.setPromptText("Tu respuesta");
        Button btnResponder = new Button("Responder");
        Label lblFeedback = new Label("Aciertos: 0 / 5");
        Button btnVolver = new Button("Volver al menú");

        btnResponder.setOnAction(e -> {
            if (indice[0] >= preguntas.length) {
                indice[0] = 0;
                aciertos[0] = 0;
                txtRespuesta.clear();
                btnResponder.setText("Responder");
                lblPregunta.setText(preguntas[0]);
                lblFeedback.setText("Aciertos: 0 / 5");
                return;
            }

            String respUsuario = txtRespuesta.getText().trim();
            if (respUsuario.equalsIgnoreCase(respuestasCorrectas[indice[0]])) {
                aciertos[0]++;
            }
            indice[0]++;
            txtRespuesta.clear();

            if (indice[0] < preguntas.length) {
                lblPregunta.setText(preguntas[indice[0]]);
                lblFeedback.setText("Aciertos actuales: " + aciertos[0]);
            } else {
                lblPregunta.setText("¡Quiz terminado!");
                lblFeedback.setText("Puntuación final: " + aciertos[0] + " de " + preguntas.length);
                btnResponder.setText("Jugar otra vez");
            }
        });

        btnVolver.setOnAction(e -> stage.setScene(sceneMenu));

        VBox root = new VBox(10, lblPregunta, txtRespuesta, btnResponder, lblFeedback, btnVolver);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(15));
        return new Scene(root, 380, 260);
    }

    public static void main(String[] args) {
        launch();
    }
}
