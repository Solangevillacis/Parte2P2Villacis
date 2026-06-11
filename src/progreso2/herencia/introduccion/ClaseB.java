package progreso2.herencia.introduccion;

public class ClaseB extends ClaseA{
    private int b1;

    public ClaseB(int a1, int a2, int b1){
        super(a1, a2);
        System.out.println("Constructor de la clase B");
        this.b1 = b1;
    }

    public int getB1() {
        return b1;
    }

    public void setB1(int b1) {
        this.b1 = b1;
    }
    @Override
            public void mostrarDato() {
    super.mostrarDato();
        System.out.println("b1:" +b1);
    }
}
