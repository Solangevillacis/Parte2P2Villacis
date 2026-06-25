package progreso3.ejermotor.interfaz;

import progreso3.ejermotor.negocio.Motor;

public class Main {
    public static void main(String[] args) {

    Motor m1 = new Motor();
    try{
        m1.encender();
        m1.encender();
    }catch (Exception e){
        System.out.println(e.getMessage());
    }

        try{
            m1.ajustarVelocidad(60);
            m1.mostrarDatos();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        try{
            m1.ajustarVelocidad(-100);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        try{
            m1.mostrarDatos();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        try{
            m1.apagar();
            m1.ajustarVelocidad(20);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


}
}
