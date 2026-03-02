package abstractas.implementaciones;

import abstractas.OperadorMaquinariaBase;

public class OperadorMontacargasBase extends OperadorMaquinariaBase {

    public OperadorMontacargasBase(String nombre) {
        super(nombre);
    }

    @Override
    public void operarEquipo() {
        System.out.println(nombre + " está movilizando mercancía.");
    }

}