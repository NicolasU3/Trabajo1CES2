package abstractas.implementaciones;

import abstractas.OperadorMaquinariaBase;

public class OperadorGruaBase extends OperadorMaquinariaBase {

    public OperadorGruaBase(String nombre) {
        super(nombre);
    }

    @Override
    public void operarEquipo() {
        System.out.println(nombre + " está operando una grúa.");
    }

}