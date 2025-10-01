package trabajo.practico.pkg7.eric.suarez.dubs;

abstract class Figura {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public abstract double calcularArea();
}

class Circulo extends Figura {
    private double radio;

    public Circulo(String nombre, double radio) {
        super(nombre);
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}

class Rectangulo extends Figura {
    private double base, altura;

    public Rectangulo(String nombre, double base, double altura) {
        super(nombre);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }
}

public class Punto2 {
    public static void main(String[] args) {
        Figura[] figuras = {
            new Circulo("Círculo", 5),
            new Rectangulo("Rectángulo", 4, 6)
        };

        for (Figura f : figuras) {
            System.out.println(f.nombre + " área: " + f.calcularArea());
        }
    }
}
