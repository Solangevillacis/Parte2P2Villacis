package progreso2.herencia.herenciapersona;

public class AlumnoMagister extends Alumno{
    private String Tesis;

    public AlumnoMagister(String cedula, String nombre, String universidad, String tesis) {
        super(cedula, nombre, universidad);
        Tesis = tesis;
    }

    public String getTesis() {
        return Tesis;
    }

    public void setTesis(String tesis) {
        Tesis = tesis;
    }

    @Override
    public String toString() {
        return super.toString()+"\nTesis: " + Tesis ;
    }
}
