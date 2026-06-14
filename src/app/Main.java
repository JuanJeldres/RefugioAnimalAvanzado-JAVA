package app;

import model.Cliente;
import model.Gato;
import model.Mascota;
import model.Perro;
import service.RefugioService;

public class Main {
    public static void main(String[] args) {

        RefugioService servicio = new RefugioService();
        servicio.iniciar();

Cliente c = new Cliente("Juancho");

Mascota p = new Perro("chimbo", 2);
Mascota g = new Gato("Doki", 7);

c.agregarMascota(p);
c.agregarMascota(g);

for (Mascota m : c.getMascotas()) {
        m.mostrarInfo();
        m.hacerSonido();
}
    }
}