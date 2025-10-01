package trabajo.practico.pkg7.eric.suarez.dubs;

class Animal {
    public void hacerSonido() {
        System.out.println("Sonido genérico");
    }

    public void describirAnimal() {
        System.out.println("Soy un animal.");
    }
}

class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Guau guau!");
    }
}

class Gato extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Miau miau!");
    }
}

class Vaca extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Muuu!");
    }
}

public class Punto4 {
    public static void main(String[] args) {
        Animal[] animales = {
            new Perro(),
            new Gato(),
            new Vaca()
        };

        for (Animal a : animales) {
            a.describirAnimal();  
            a.hacerSonido();   
            System.out.println("---------------");
        }
    }
}
