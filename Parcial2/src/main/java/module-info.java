module uniquindio.edu.co.poo.parcial2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires uniquindio.edu.co.poo.parcial2;


    opens uniquindio.edu.co.poo to javafx.fxml;
    exports uniquindio.edu.co.poo;
}