package progreso2.herencia.herenciapersona;

public class Profesor extends persona{
    private String Especialidad;

    public Profesor(String cedula, String nombre, String especialidad) {
        super(cedula, nombre);
        Especialidad = especialidad;
    }

    public String getEspecialidad() {
        return Especialidad;
    }

    public void setEspecialidad(String especialidad) {
        Especialidad = especialidad;
    }

    @Override
    public String toString() {
        return super.toString()+"\nEspecialidad: " + Especialidad ;
    }
}
