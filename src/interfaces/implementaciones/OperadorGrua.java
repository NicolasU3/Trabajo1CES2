package interfaces.implementaciones;

import interfaces.OperadorMaquinaria;

public class OperadorGrua implements OperadorMaquinaria {

    //SOBREESCRIBIR EL METODO COMUN
    @Override
    public void operarEquipo() {
        System.out.println("El operador de grúa está levantando materiales pesados.");
    }

}