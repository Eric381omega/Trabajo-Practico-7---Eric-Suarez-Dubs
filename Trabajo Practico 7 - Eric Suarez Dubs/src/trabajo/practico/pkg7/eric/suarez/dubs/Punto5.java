package trabajo.practico.pkg7.eric.suarez.dubs;

interface Pagable {
    void pagar();
}

class TarjetaCredito implements Pagable {
    @Override
    public void pagar() {
        System.out.println("Pago con tarjeta de crédito");
    }
}

class Transferencia implements Pagable {
    @Override
    public void pagar() {
        System.out.println("Pago por transferencia bancaria");
    }
}

class Efectivo implements Pagable {
    @Override
    public void pagar() {
        System.out.println("Pago en efectivo");
    }
}

class ProcesadorPagos {
    public static void procesarPago(Pagable medio) {
        medio.pagar();
    }
}

public class Punto5 {
    public static void main(String[] args) {
        Pagable[] pagos = {
            new TarjetaCredito(),
            new Transferencia(),
            new Efectivo()
        };

        for (Pagable p : pagos) {
            ProcesadorPagos.procesarPago(p);
            System.out.println("---------------");
        }
    }
}

