package progreso3.excepciones;

public class ExCadena {
    public static void main(String[] args){
        try{
            a(60);
            System.out.println("Retiro exitoso");
        }catch (Exception e){
            e.printStackTrace();
        }
        System.out.println("Gracias por confiar en nosotros");

    }

    public static void a(int num)throws Exception{
        b(num);
    }

    public static void b(int num)throws Exception{
        c(num);
    }
    public static void c(int num){
        if(num<100){
            throw new ArithmeticException("El valor mínimo a retirar debe ser 100 ");
        }

    }
}
