package main;

import interfaces.OperadorMaquinaria;
import interfaces.implementaciones.*;

import java.util.ArrayList;
import java.util.List;

public class MainInterfaces {

    public static void main(String[] args) {

        //CREAR LISTA Y AGREGAR UNA INSTANCIA DE CADA TIPO
        List<OperadorMaquinaria> operadores = new ArrayList<>();

        operadores.add(new OperadorGrua());
        operadores.add(new OperadorExcavadora());
        operadores.add(new OperadorMontacargas());

        //RECORRER LISTA CON FOR EACH E INVOCAR METODO COMUN
        for (OperadorMaquinaria op : operadores) {
            op.operarEquipo();
        }

    }

}