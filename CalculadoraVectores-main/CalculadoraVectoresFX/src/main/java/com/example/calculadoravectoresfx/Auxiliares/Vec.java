package com.example.calculadoravectoresfx.Auxiliares;

import java.util.Vector;

public class Vec {
    // Clase Vector para representar la magnitud y el ángulo

        private double magnitud;
        private double angulo;

        public Vec(double magnitud, double angulo) {
            this.magnitud = magnitud;
            this.angulo = angulo;
        }

        public double getMagnitud() {
            return magnitud;
        }

        public void setMagnitud(double magnitud) {
            this.magnitud = magnitud;
        }

        public double getAngulo() {
            return angulo;
        }

        public void setAngulo(double angulo) {
            this.angulo = angulo;
        }

        public Vec sumar(Vec otro) {
            // Convertir ambos vectores a sus componentes en X e Y
            double x1 = magnitud * Math.cos(Math.toRadians(angulo));
            double y1 = magnitud * Math.sin(Math.toRadians(angulo));
            double x2 = otro.magnitud * Math.cos(Math.toRadians(otro.angulo));
            double y2 = otro.magnitud * Math.sin(Math.toRadians(otro.angulo));

            // Sumar las componentes
            double xResultante = x1 + x2;
            double yResultante = y1 + y2;

            // Calcular la magnitud y el ángulo del vector resultante
            double magnitudResultante = Math.sqrt(xResultante * xResultante + yResultante * yResultante);
            double anguloResultante = Math.toDegrees(Math.atan2(yResultante, xResultante));

            return new Vec(magnitudResultante, anguloResultante);
        }

        public Vec restar(Vec otro) {
            // Convertir ambos vectores a sus componentes en X e Y
            double x1 = magnitud * Math.cos(Math.toRadians(angulo));
            double y1 = magnitud * Math.sin(Math.toRadians(angulo));
            double x2 = otro.magnitud * Math.cos(Math.toRadians(otro.angulo));
            double y2 = otro.magnitud * Math.sin(Math.toRadians(otro.angulo));

            // Restar las componentes
            double xResultante = x1 - x2;
            double yResultante = y1 - y2;

            // Calcular la magnitud y el ángulo del vector resultante
            double magnitudResultante = Math.sqrt(xResultante * xResultante + yResultante * yResultante);
            double anguloResultante = Math.toDegrees(Math.atan2(yResultante, xResultante));

            return new Vec(magnitudResultante, anguloResultante);
        }

}
