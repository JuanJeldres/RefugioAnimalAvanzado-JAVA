package service;

import model.Cliente;
import model.Gato;
import model.Mascota;
import model.Perro;
import util.InputUtil;

import java.util.ArrayList;
import java.util.List;

/*import java.util.Scanner;*/

public class RefugioService {
    private List<Cliente> clientes = new ArrayList<>();

    /*Scanner sc = new Scanner(System.in);*/

    public void iniciar() {
        boolean salir = false;
        int eleccionMenu;

        do {
            System.out.println("\n=== REFUGIO ANIMAL ===");
            System.out.println("1) Crear cliente");
            System.out.println("2) Registrar mascota");
            System.out.println("3) Ver clientes y mascotas");
            System.out.println("0) Salir");

            eleccionMenu = InputUtil.leerInt();

            switch (eleccionMenu) {
                case 1 -> crearCliente();
                case 2 -> registrarMascota();
                case 3 -> mostrarDatos();
                case 0 -> {
                    salir = true;
                    System.out.println("saliendo...");
                }
                default -> System.out.println("Opción inválida");
            }
        } while (eleccionMenu != 0);
}

    //1 crear cliente
    private void crearCliente() {
        System.out.println("nombre del cliente: ");
        String nombre = InputUtil.leerString();

        clientes.add(new Cliente(nombre));
        System.out.println("el cliente ha sido creado señor o señora");
    }
//registrar mascota
    private void registrarMascota() {

        if (clientes.isEmpty()) {
            System.out.println("No hay clientes");
            return;
        }

        System.out.println("Clientes:");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println(i + ") " + clientes.get(i).getNombre());
        }

        System.out.print("Elige cliente: ");
        int index = InputUtil.leerInt();

        if (index < 0 || index >= clientes.size()) {
            System.out.println("Cliente inválido");
            return;
        }

        System.out.println("registre su mascota, nombre: ");
        String nombreMascota = InputUtil.leerString();

        System.out.println("Edad: ");
        int edadMascota = InputUtil.leerInt();

        System.out.println("Tipo: 1 Perro | 2 Gato");
        int tipo = InputUtil.leerInt();

        Mascota m;

        switch (tipo) {
            case 1 -> m = new Perro(nombreMascota, edadMascota);
            case 2 -> m = new Gato(nombreMascota, edadMascota);
            default -> {
                System.out.println("Tipo inválido");
                return;
            }
        }

        clientes.get(index).agregarMascota(m); // del index seleccionado del cliente, tipo juan = 0 o maria = 1,
        System.out.println("Mascota registrada");
    }

    private void mostrarDatos() {

        if (clientes.isEmpty()) {
            System.out.println("No hay datos");
            return;
        }

        for (Cliente c : clientes) {
            System.out.println("\nCliente: " + c.getNombre());

            for (Mascota m : c.getMascotas()) {
                m.mostrarInfo();
                m.hacerSonido();
            }
        }

    }

}
