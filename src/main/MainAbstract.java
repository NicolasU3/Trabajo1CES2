package main;

import abstractas.OperadorMaquinariaBase;
import abstractas.implementaciones.*;

import java.util.ArrayList;
import java.util.List;

public class MainAbstract {

    public static void main(String[] args) {

        //CREAR LISTA Y AGREGAR INSTANCIA DE CADA SUBTIPO
        List<OperadorMaquinariaBase> operadores = new ArrayList<>();

        operadores.add(new OperadorGruaBase("Carlos"));
        operadores.add(new OperadorExcavadoraBase("Laura"));
        operadores.add(new OperadorMontacargasBase("Miguel"));

        //RECORRER LISTA CON FOR EACH E INVOCAR METODO ABSTRACTO
        for (OperadorMaquinariaBase op : operadores) {
            op.operarEquipo();
        }

    }

}