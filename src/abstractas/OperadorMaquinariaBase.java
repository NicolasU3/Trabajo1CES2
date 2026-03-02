package abstractas;

//CLASE ABSTRACTA
public abstract class OperadorMaquinariaBase {

    //ATRIBUTO
    protected String nombre;

    //CONSTRUCTOR
    public OperadorMaquinariaBase(String nombre) {
        this.nombre = nombre;
    }


    //METODO ABSTRACTO
    public abstract void operarEquipo();

}