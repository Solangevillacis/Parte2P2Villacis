package progreso2.herencia.herenciapersona;

public class persona {
    private String cedula;
    private String nombre;

    public persona(String cedula, String nombre) {
        this.cedula = cedula;
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return  "\ncedula: " + cedula +
                "\nnombre: " + nombre ;
    }
}
