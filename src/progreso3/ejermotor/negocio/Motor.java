package progreso3.ejermotor.negocio;

public class Motor {
        private boolean estado;
        private int velocidad;


        public void encender()throws Exception{
            if(estado)
                throw new Exception("El motor ya se encuentra encendido");
            else{
                estado = true;
                throw new Exception ("El motor se ha encendido");

            }
        }
        public void apagar()throws Exception{
            if(estado){
                estado = false;
                velocidad = 0;
                throw new Exception("El motor ha sido apagado");}
            else{
                throw new Exception("El motor se encuentra apagado");
            }
        }
        public void ajustarVelocidad(int nuevaVelocidad)throws Exception{
            if(estado){
                if (nuevaVelocidad < 0 || nuevaVelocidad > 100){
                    throw new Exception("El dato es erroneo");
                }else{
                    velocidad = nuevaVelocidad;
                }
            }else
                throw new Exception("no se puede setear velocidad si el motor està apagado");

        }
        public void mostrarDatos()throws Exception{
            if(estado){
                throw new Exception("El motor esta Encendido y la velocidad es: "+velocidad);

            }
            else throw new Exception("El motor esta Apagado");
        }
}
