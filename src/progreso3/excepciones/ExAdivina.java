package progreso3.excepciones;

import java.util.Scanner;

public class ExAdivina {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(System.in);
        int num = 0;
        boolean valido = false;

        do {
            try {
                System.out.println("Ingrese un numero entre 1 y 10: ");
                num = Integer.parseInt(sc.nextLine());
                if (num < 1 || num > 10) {
                    throw new Exception("el numero debe estar entre 1 y 10");
                }
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Tiene que ingresar un numero del 1 al 10");
            } catch (Exception e) {
                System.out.println("Mal " + e.getMessage());
            }
        } while (!valido);
        if(num==7){
            throw new Exception("ERES EL BICHO SIUUUUU");
        }
        if (num==10){
            throw new Exception("ERES EL GOAT MESSI");
        }

        System.out.println("Numero ingresado correctamente: " + num);
    }
}
