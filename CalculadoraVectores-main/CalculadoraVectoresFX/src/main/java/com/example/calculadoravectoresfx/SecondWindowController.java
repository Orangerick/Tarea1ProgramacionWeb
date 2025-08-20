package com.example.calculadoravectoresfx;

import com.example.calculadoravectoresfx.Auxiliares.Vec;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class SecondWindowController {

    @FXML
    private Button btnRegresar;

    @FXML
    private Label lblAnguloR;

    @FXML
    private Label lblAx;

    @FXML
    private Label lblAy;

    @FXML
    private Label lblBx;

    @FXML
    private Label lblBy;

    @FXML
    private Label lblR;

    @FXML
    private Label lblRx;

    @FXML
    private Label lblRy;

    @FXML
    private Label lblValores1;

    @FXML
    private Label lblValores2;

    @FXML
    private ImageView imgLogo;


    @FXML
    void btnRegresarClicked(ActionEvent event) {
        // Obtener la ventana actual y cerrarla
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    public void setDatos(Vec vectorA, Vec vectorB, Vec resultado, Stage stagePrincipal) {
        // Actualizar los labels con los datos de los vectores
        lblValores1.setText("Magnitud = " + String.format(String.valueOf(vectorA.getMagnitud())) + " Angulo = " + String.format(String.valueOf(vectorA.getAngulo())) );
        lblValores2.setText("Magnitud = " + String.format(String.valueOf(vectorB.getMagnitud())) + " Angulo = " + String.format(String.valueOf(vectorB.getAngulo())) );


        lblAx.setText("A_x: " + "(" + String.format(String.valueOf(vectorA.getMagnitud())) + ")Cos(" + String.format(String.valueOf(vectorA.getAngulo())) + ")" + " = " + String.format("%.2f", vectorA.getMagnitud() * Math.cos(Math.toRadians(vectorA.getAngulo()))));
        lblAy.setText("A_y: " + "(" + String.format(String.valueOf(vectorA.getMagnitud())) + ")Sen(" + String.format(String.valueOf(vectorA.getAngulo())) + ")" + " = " + String.format("%.2f", vectorA.getMagnitud() * Math.sin(Math.toRadians(vectorA.getAngulo()))));
        lblBx.setText("B_x: " + "(" + String.format(String.valueOf(vectorB.getMagnitud())) + ")Cos(" + String.format(String.valueOf(vectorB.getAngulo())) + ")" + " = " + String.format("%.2f", vectorB.getMagnitud() * Math.cos(Math.toRadians(vectorB.getAngulo()))));
        lblBy.setText("B_y: " + "(" + String.format(String.valueOf(vectorB.getMagnitud())) + ")Sen(" + String.format(String.valueOf(vectorB.getAngulo())) + ")" + " = " + String.format("%.2f", vectorB.getMagnitud() * Math.sin(Math.toRadians(vectorB.getAngulo()))));
        lblRx.setText("R_x: " + String.format("%.2f", vectorA.getMagnitud() * Math.cos(Math.toRadians(vectorA.getAngulo()))) + " + (" + String.format("%.2f", vectorB.getMagnitud() * Math.cos(Math.toRadians(vectorB.getAngulo()))) + ")" + " = " + String.format("%.2f", resultado.getMagnitud() * Math.cos(Math.toRadians(resultado.getAngulo()))));
        lblRy.setText("R_y: " + String.format("%.2f", vectorA.getMagnitud() * Math.sin(Math.toRadians(vectorA.getAngulo()))) + " + (" + String.format("%.2f", vectorB.getMagnitud() * Math.sin(Math.toRadians(vectorB.getAngulo()))) + ")" + " = " + String.format("%.2f", resultado.getMagnitud() * Math.sin(Math.toRadians(resultado.getAngulo()))));
        lblR.setText("R: ((" +String.format("%.2f", resultado.getMagnitud() * Math.cos(Math.toRadians(resultado.getAngulo()))) + ")^2 + (" + String.format("%.2f", resultado.getMagnitud() * Math.sin(Math.toRadians(resultado.getAngulo()))) + " )^2)^1/2 = " + String.format("%.2f", resultado.getMagnitud()));
        lblAnguloR.setText("θR:  tan ^-1(" + String.format("%.2f", resultado.getMagnitud() * Math.sin(Math.toRadians(resultado.getAngulo()))) + " / " + String.format("%.2f", resultado.getMagnitud() * Math.cos(Math.toRadians(resultado.getAngulo()))) + ")  = " + String.format("%.2f", resultado.getAngulo()));

//        // Mantener referencia a la ventana principal
//        this.stagePrincipal = stagePrincipal;
    }

}
