module com.dlopez.tarea11f {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.dlopez.tarea11f to javafx.fxml;
    exports com.dlopez.tarea11f;
}