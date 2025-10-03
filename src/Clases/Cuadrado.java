package Clases;
import java.awt.Color;

public class Cuadrado extends Rectangulo{
    public Cuadrado(double base, double altura, double lado1, double lado2, Color color) {
        super(base, altura, lado1, lado2, color);
    }
    @Override
    public double périmetro() {
        return this.lado1*4;
    }

    @Override
    public double area() {
        return this.lado1*this.lado1;
    }
}

