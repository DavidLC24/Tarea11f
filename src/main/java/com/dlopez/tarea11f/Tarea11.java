package com.dlopez.tarea11f;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class Tarea11 extends Application {
    private static Scene scene, scene2,scene3, scene4;

    @Override
    public void start(Stage stage) throws IOException {
        stage.setTitle("Tarea11. Tarea final UT1");
        VBox root= new VBox();
        scene= new Scene(root, 340,220);

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
