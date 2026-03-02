package interfaces.implementaciones;

import interfaces.OperadorMaquinaria;

public class OperadorExcavadora implements OperadorMaquinaria {

    //SOBREESCRIBIR EL METODO COMUN
    @Override
    public void operarEquipo() {
        System.out.println("El operador de excavadora está removiendo tierra.");
    }

}