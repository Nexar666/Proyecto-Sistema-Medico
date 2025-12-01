package ejecutable;

import Controlador.Controlador;

public class Main {
    public static void main(String[] args) {
        Controlador controlador = new Controlador();
        controlador.iniciarAplicacion();
        System.out.println("Sistema Hospitalario iniciado!");
    }
}