package interfaces.implementaciones;

import interfaces.OperadorMaquinaria;

public class OperadorMontacargas implements OperadorMaquinaria {

    //SOBREESCRIBIR EL METODO COMUN
    @Override
    public void operarEquipo() {
        System.out.println("El operador de montacargas está trasladando mercancía.");
    }

}