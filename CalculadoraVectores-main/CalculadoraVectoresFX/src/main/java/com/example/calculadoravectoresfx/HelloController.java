package com.example.calculadoravectoresfx;

import com.example.calculadoravectoresfx.Auxiliares.Vec;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;


import java.io.IOException;
import java.util.Vector;

public class HelloController {

    @FXML
    private Canvas CanvaVector;

    @FXML
    private Button btnRestar;

    @FXML
    private Button btnSumar;

    @FXML
    private Button btnProcedimiento;

    @FXML
    private TextField txfAnguloDos;

    @FXML
    private TextField txfAnguloUno;

    @FXML
    private TextField txfMagnitudDos;

    @FXML
    private TextField txfMagnitudUno;

    @FXML
    private Label lblAngulo;

    @FXML
    private Label lblCompX;

    @FXML
    private Label lblCompY;

    @FXML
    private Label lblMagnitud;

    private boolean Suma;

    private Vec vectorUno;
    private Vec vectorDos;

    @FXML
    private void initialize() {
        // Inicializar los vectores
        vectorUno = new Vec(0, 0);
        vectorDos = new Vec(0, 0);
        // Dibuja el plano cartesiano al inicio
        dibujarPlanoCartesiano();

    }

    @FXML
    void btnMostrarProcedimiento(ActionEvent event) {
        if (!validarDatos()) {
            return; // Si la validación falla, no continuar
        }
        if (Suma) {
            try {
                // Cargar el archivo FXML de la nueva ventana
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("SecondWindow.fxml"));
                Parent root = fxmlLoader.load();

                // Obtener el controlador de la segunda ventana
                SecondWindowController secondWindowController = fxmlLoader.getController();

                // Crear los vectores A, B y el resultado (puedes usar sumar o restar, según el caso)
                Vec vectorA = new Vec(Double.parseDouble(txfMagnitudUno.getText()), Double.parseDouble(txfAnguloUno.getText()));
                Vec vectorB = new Vec(Double.parseDouble(txfMagnitudDos.getText()), Double.parseDouble(txfAnguloDos.getText()));
                Vec resultado = vectorA.sumar(vectorB); // Puedes usar vectorA.restar(vectorB) si es resta

                // Pasar los datos al controlador de la segunda ventana
                secondWindowController.setDatos(vectorA, vectorB, resultado, (Stage) CanvaVector.getScene().getWindow());

                // Crear una nueva escena y ventana
                Scene scene = new Scene(root);
                Stage stage = new Stage();
                stage.setTitle("Procedimiento Suma");
                stage.setScene(scene);

                // Mostrar la nueva ventana
                stage.initStyle(StageStyle.UTILITY);
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.show();
            } catch (IOException e) {
                mostrarAlerta("Error", "No se pudo abrir la ventana de procedimiento: " + e.getMessage());

            }
        }
        else {
            try {
                // Cargar el archivo FXML de la nueva ventana
                FXMLLoader fxmlLoaderR = new FXMLLoader(getClass().getResource("Resta.fxml"));
                Parent root = fxmlLoaderR.load();

                // Obtener el controlador de la segunda ventana
                RestaController restaController = fxmlLoaderR.getController();

                // Crear los vectores A, B y el resultado (puedes usar sumar o restar, según el caso)
                Vec vectorA = new Vec(Double.parseDouble(txfMagnitudUno.getText()), Double.parseDouble(txfAnguloUno.getText()));
                Vec vectorB = new Vec(Double.parseDouble(txfMagnitudDos.getText()), Double.parseDouble(txfAnguloDos.getText()));
                Vec resultado = vectorA.restar(vectorB); // Puedes usar vectorA.restar(vectorB) si es resta

                // Pasar los datos al controlador de la segunda ventana
                restaController.setDatos(vectorA, vectorB, resultado, (Stage) CanvaVector.getScene().getWindow());

                // Crear una nueva escena y ventana
                Scene scene = new Scene(root);
                Stage stage = new Stage();
                stage.setTitle("Procedimiento Resta");
                stage.setScene(scene);

                // Mostrar la nueva ventana
                stage.initStyle(StageStyle.UTILITY);
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.show();
            } catch (IOException e) {
                mostrarAlerta("Error", "No se pudo abrir la ventana de procedimiento: " + e.getMessage());

            }
        }
    }


    private void dibujarPlanoCartesiano() {
//        GraphicsContext gc = CanvaVector.getGraphicsContext2D();
//        double width = CanvaVector.getWidth();
//        double height = CanvaVector.getHeight();
//
//        // Limpia el Canvas
//        gc.clearRect(0, 0, width, height);
//
//        // Dibuja el plano cartesiano
//        gc.setStroke(Color.GRAY);
//        gc.setLineWidth(1);
//
//        // Línea vertical (eje Y)
//        gc.strokeLine(width / 2, 0, width / 2, height);
//        // Línea horizontal (eje X)
//        gc.strokeLine(0, height / 2, width, height / 2);
        GraphicsContext gc = CanvaVector.getGraphicsContext2D();
        double width = CanvaVector.getWidth();
        double height = CanvaVector.getHeight();

        // Limpia el Canvas
        gc.clearRect(0, 0, width, height);

        // Configuración de la escala
        double escala = 20.0; // Cada 20 unidades

        // Dibujar la cuadrícula
        gc.setStroke(Color.LIGHTGRAY);
        gc.setLineWidth(0.5);

        // Dibujar las líneas verticales de la cuadrícula
        for (double x = escala; x < width / 2; x += escala) {
            gc.strokeLine(width / 2 + x, 0, width / 2 + x, height);
            gc.strokeLine(width / 2 - x, 0, width / 2 - x, height);
        }

        // Dibujar las líneas horizontales de la cuadrícula
        for (double y = escala; y < height / 2; y += escala) {
            gc.strokeLine(0, height / 2 + y, width, height / 2 + y);
            gc.strokeLine(0, height / 2 - y, width, height / 2 - y);
        }

        // Dibujar los ejes principales
        gc.setStroke(Color.GRAY);
        gc.setLineWidth(1.0);
        // Línea vertical (eje Y)
        gc.strokeLine(width / 2, 0, width / 2, height);
        // Línea horizontal (eje X)
        gc.strokeLine(0, height / 2, width, height / 2);

        // Dibujar las marcas en los ejes
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(1.0);

        // Marcas en el eje X
        for (double x = escala; x < width / 2; x += escala) {
            gc.strokeLine(width / 2 + x, height / 2 - 5, width / 2 + x, height / 2 + 5);
            gc.strokeLine(width / 2 - x, height / 2 - 5, width / 2 - x, height / 2 + 5);
        }

        // Marcas en el eje Y
        for (double y = escala; y < height / 2; y += escala) {
            gc.strokeLine(width / 2 - 5, height / 2 + y, width / 2 + 5, height / 2 + y);
            gc.strokeLine(width / 2 - 5, height / 2 - y, width / 2 + 5, height / 2 - y);
        }
    }

    private void dibujarVector(double magnitud, double angulo, Color color) {
        GraphicsContext gc = CanvaVector.getGraphicsContext2D();
        double width = CanvaVector.getWidth();
        double height = CanvaVector.getHeight();

        // Convertir el ángulo a radianes
        double anguloRad = Math.toRadians(angulo);

        // Calcular las componentes del vector
        double xFinal = width / 2 + magnitud * Math.cos(anguloRad);
        double yFinal = height / 2 - magnitud * Math.sin(anguloRad);

        // Dibujar el vector
        gc.setStroke(color);
        gc.setLineWidth(2);
        gc.strokeLine(width / 2, height / 2, xFinal, yFinal);
    }


    private void actualizarVectores() {
        // Leer los valores de los TextField
        double magnitudUno = Double.parseDouble(txfMagnitudUno.getText());
        double anguloUno = Double.parseDouble(txfAnguloUno.getText());
        double magnitudDos = Double.parseDouble(txfMagnitudDos.getText());
        double anguloDos = Double.parseDouble(txfAnguloDos.getText());

        // Actualizar los vectores con los nuevos valores
        vectorUno.setMagnitud(magnitudUno);
        vectorUno.setAngulo(anguloUno);
        vectorDos.setMagnitud(magnitudDos);
        vectorDos.setAngulo(anguloDos);
    }

    @FXML
    private void btnSumarClicked() {
        try {
            if (!validarDatos()) {
                return; // Si la validación falla, no continuar
            }
            // Actualizar los vectores con los valores actuales
            actualizarVectores();

            // Dibujar el plano cartesiano y los vectores
            dibujarPlanoCartesiano();
            dibujarVector(vectorUno.getMagnitud(), vectorUno.getAngulo(), Color.RED);
            dibujarVector(vectorDos.getMagnitud(), vectorDos.getAngulo(), Color.BLUE);

            // Sumar los vectores
            Vec resultado = vectorUno.sumar(vectorDos);

            // Dibujar el vector resultante en verde
            dibujarVector(resultado.getMagnitud(), resultado.getAngulo(), Color.GREEN);

            // Actualizar el texto del componente X
            double componenteX = resultado.getMagnitud() * Math.cos(Math.toRadians(resultado.getAngulo()));
            lblCompX.setText("Componente X: " + String.format("%.2f", componenteX));
            // Actualizar el texto del componente y
            double componenteY = resultado.getMagnitud() * Math.sin(Math.toRadians(resultado.getAngulo()));
            lblCompY.setText("Componente Y: " + String.format("%.2f", componenteY));
            // Actualizar el texto del componente Magnitud Y angulo
            lblMagnitud.setText("Magnitud: " + String.format("%.2f", resultado.getMagnitud()));
            lblAngulo.setText("Ángulo: " + String.format("%.2f", resultado.getAngulo()));

            Suma = true;

        } catch (Exception e) {
            mostrarAlerta("Error", "Ocurrió un error al sumar los vectores: " + e.getMessage());
        }
    }

    @FXML
    private void btnRestarClicked() {
        try {
            if (!validarDatos()) {
                return; // Si la validación falla, no continuar
            }
            // Actualizar los vectores con los valores actuales
            actualizarVectores();

            // Dibujar el plano cartesiano y los vectores
            dibujarPlanoCartesiano();
            dibujarVector(vectorUno.getMagnitud(), vectorUno.getAngulo(), Color.RED);
            dibujarVector(vectorDos.getMagnitud(), vectorDos.getAngulo(), Color.BLUE);

            // Restar los vectores
            Vec resultado = vectorUno.restar(vectorDos);

            // Dibujar el vector resultante en púrpura
            dibujarVector(resultado.getMagnitud(), resultado.getAngulo(), Color.PURPLE);

            // Actualizar el texto del componente X
            double componenteX = resultado.getMagnitud() * Math.cos(Math.toRadians(resultado.getAngulo()));
            lblCompX.setText("Componente X: " + String.format("%.2f", componenteX));
            // Actualizar el texto del componente Y
            double componenteY = resultado.getMagnitud() * Math.sin(Math.toRadians(resultado.getAngulo()));
            lblCompY.setText("Componente Y: " + String.format("%.2f", componenteY));
            // Actualizar el texto del componente Magnitud Y angulo
            lblMagnitud.setText("Magnitud: " + String.format("%.2f", resultado.getMagnitud()));
            lblAngulo.setText("Ángulo: " + String.format("%.2f", resultado.getAngulo()));

            Suma = false;


        } catch (Exception e) {
            mostrarAlerta("Error", "Ocurrió un error al sumar los vectores: " + e.getMessage());
        }
    }

    // Metodo para validar los datos ingresados
    private boolean validarDatos() {
        try {
            // Intentar convertir los valores de los TextField a números
            Double.parseDouble(txfMagnitudUno.getText());
            Double.parseDouble(txfAnguloUno.getText());
            Double.parseDouble(txfMagnitudDos.getText());
            Double.parseDouble(txfAnguloDos.getText());
            return true; // Si la conversión es exitosa, los datos son válidos
        } catch (NumberFormatException e) {
            // Mostrar alerta si los datos no son números
            mostrarAlerta("Datos inválidos", "Por favor, ingresa valores numéricos válidos para las magnitudes y ángulos.");
            return false;
        }
    }

    // Metodo para mostrar una alerta
    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }


}
