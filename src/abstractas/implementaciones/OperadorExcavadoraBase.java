package abstractas.implementaciones;

import abstractas.OperadorMaquinariaBase;

public class OperadorExcavadoraBase extends OperadorMaquinariaBase {

    public OperadorExcavadoraBase(String nombre) {
        super(nombre);
    }

    @Override
    public void operarEquipo() {
        System.out.println(nombre + " está excavando terreno.");
    }

}