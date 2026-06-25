package progreso3.club;
import java.util.ArrayList;
import progreso3.club.Socio.Tipo;

/**
 * Clase que modela un club.
 */
public class Club
{

    // -----------------------------------------------------------------
    // Constantes
    // -----------------------------------------------------------------

    /**
     * Cantidad máxima de socios VIP que acepta el club.
     */
    public final static int MAXIMO_VIP = 3;

    // -----------------------------------------------------------------
    // Atributos
    // -----------------------------------------------------------------
    /**
     * Lista de socios del club.
     */
    private ArrayList<Socio> socios;

    // -----------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------

    /**
     * Constructor de la clase. <br>
     * <b>post: </b> Se inicializó la lista de socios.
     */
    public Club( )
    {
        socios = new ArrayList<Socio>( );
    }

    // -----------------------------------------------------------------
    // Métodos
    // -----------------------------------------------------------------

    /**
     * Retorna los socios afiliados al club.
     * @return Lista de socios.
     */
    public ArrayList<Socio> darSocios( )
    {
        return socios;
    }

    /**
     * Afilia un nuevo socio al club. <br>
     * <b>pre: </b> La lista de socios está inicializada. <br>
     * <b>post: </b> Se ha afiliado un nuevo socio en el club con los datos dados.
     * @param pCedula Cédula del socio a afiliar. pCedula != null && pCedula != "".
     * @param pNombre Nombre del socio a afiliar. pNombre != null && pNombre != "".
     * @param pTipo Es el tipo de subscripción del socio. pTipo != null.
     * @throws Exception Si ya existe un socio con esa cédula, o si se quiere afiliar
     *         un socio VIP y ya se alcanzó el máximo de socios VIP permitidos.
     */
    public void afiliarSocio( String pCedula, String pNombre, Tipo pTipo ) throws Exception
    {
        // Revisar que no haya ya un socio con la misma cédula
        Socio s = buscarSocio( pCedula );
        if( s != null )
        {
            throw new Exception( "Ya existe un socio afiliado con la cédula " + pCedula );
        }

        // Revisar que no se haya alcanzado el límite de subscripciones VIP
        if( pTipo == Tipo.VIP && contarSociosVIP( ) == MAXIMO_VIP )
        {
            throw new Exception( "El club en el momento no acepta más socios VIP" );
        }

        // Se crea el objeto del nuevo socio y se agrega al club
        Socio nuevoSocio = new Socio( pCedula, pNombre, pTipo );
        socios.add( nuevoSocio );
    }

    /**
     * Retorna el socio con la cédula dada. <br>
     * <b> pre:<b> La lista de socios está inicializada.<br>
     * @param pCedulaSocio Cédula del socio buscado. pCedulaSocio != null && pCedulaSocio != "".
     * @return El socio buscado, null si el socio buscado no existe.
     */
    public Socio buscarSocio( String pCedulaSocio )
    {
        Socio elSocio = null;

        boolean encontre = false;
        int numSocios = socios.size( );
        for( int i = 0; i < numSocios && !encontre; i++ )
        {
            Socio s = socios.get( i );
            if( s.darCedula( ).equals( pCedulaSocio ) )
            {
                elSocio = s;
                encontre = true;
            }
        }

        return elSocio;
    }

    /**
     * Retorna la cantidad de socios VIP que tiene el club.<br>
     * <b> pre: </b> La lista de socios está inicializada.
     * @return Número de socios VIP.
     */
    public int contarSociosVIP( )
    {
        int conteo = 0;
        for( Socio socio : socios )
        {
            if( socio.darTipo( ) == Tipo.VIP )
            {
                conteo++;
            }
        }
        return conteo;
    }

    /**
     * Retorna la lista de autorizados del socio con la cédula dada.<br>
     * <b> pre: </b> La lista de socios está inicializada.<br>
     * @param pCedulaSocio La cédula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @return La lista de autorizados del socio.
     * @throws Exception Si no existe un socio con la cédula dada.
     */
    public ArrayList<String> darAutorizadosSocio( String pCedulaSocio ) throws Exception
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            throw new Exception( "No existe un socio con la cédula " + pCedulaSocio );
        }

        ArrayList<String> autorizados = new ArrayList<String>( );
        autorizados.add( s.darNombre( ) );
        autorizados.addAll( s.darAutorizados( ) );

        return autorizados;
    }

    /**
     * Agrega una nueva persona autorizada por el socio con la cédula dada. <br>
     * <b>pre:<b/> El socio con la cédula dada existe. <b>post: </b> Se agregó el nuevo autorizado.
     * @param pCedulaSocio La cédula del socio al cual se va a agregar el autorizado. pCedulaSocio != null && pCedulaSocio != "".
     * @param pNombreAutorizado El nombre de la persona a autorizar. pNombreAutorizado != null && pNombre != "".
     * @throws Exception Si no existe el socio, o si la operación incumple alguna regla de negocio.
     */
    public void agregarAutorizadoSocio( String pCedulaSocio, String pNombreAutorizado ) throws Exception
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            throw new Exception( "No existe un socio con la cédula " + pCedulaSocio );
        }
        s.agregarAutorizado( pNombreAutorizado );
    }

    /**
     * Elimina la persona autorizada por el socio con la cédula dada.
     * @param pCedulaSocio La cédula del socio que autorizó a la persona a eliminar. pCedulaSocio != null && pCedulaSocio != "".
     * @param pNombreAutorizado El nombre del autorizado a eliminar. pNombreAutorizado != null && pNombreAutorizado != "".
     * @throws Exception Si no existe el socio, o si el autorizado no puede ser eliminado.
     */
    public void eliminarAutorizadoSocio( String pCedulaSocio, String pNombreAutorizado ) throws Exception
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            throw new Exception( "No existe un socio con la cédula " + pCedulaSocio );
        }
        s.eliminarAutorizado( pNombreAutorizado );
    }

    /**
     * Registra un consumo a un socio o a su autorizado. <br>
     * <b>post: </b> Se agregó una nueva factura al vector del socio.
     * @param pCedulaSocio La cédula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @param pNombreCliente El nombre la persona que realizó en consumo. pNombreCliente != null && pNombreCliente != "".
     * @param pConcepto El concepto del consumo. pConcepto != null && pConcepto != "".
     * @param pValor El valor del consumo. pValor >= 0.
     * @throws Exception Si no existe el socio, o si no tiene fondos suficientes para el consumo.
     */
    public void registrarConsumo( String pCedulaSocio, String pNombreCliente, String pConcepto, double pValor ) throws Exception
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            throw new Exception( "No existe un socio con la cédula " + pCedulaSocio );
        }
        s.registrarConsumo( pNombreCliente, pConcepto, pValor );
    }

    /**
     * Retorna la lista de facturas de un socio. <br>
     * <b>pre:<b> Existe el socio con la cédula dada.
     * @param pCedulaSocio La cédula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @return La lista de facturas del socio.
     * @throws Exception Si no existe un socio con la cédula dada.
     */
    public ArrayList<Factura> darFacturasSocio( String pCedulaSocio ) throws Exception
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            throw new Exception( "No existe un socio con la cédula " + pCedulaSocio );
        }
        return s.darFacturas( );
    }

    /**
     * Realiza el pago de la factura de un socio. <br>
     * <b>post: </b> Se borró la factura del vector del socio. <br>
     * @param pCedulaSocio La cédula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @param pFacturaIndice El índice de la factura a pagar. pFacturaIndice >= 0.
     * @throws Exception Si no existe el socio, si el índice no es válido, o si no posee fondos suficientes.
     */
    public void pagarFacturaSocio( String pCedulaSocio, int pFacturaIndice ) throws Exception
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            throw new Exception( "No existe un socio con la cédula " + pCedulaSocio );
        }
        if( pFacturaIndice < 0 || pFacturaIndice >= s.darFacturas( ).size( ) )
        {
            throw new Exception( "No existe una factura con ese número para este socio" );
        }
        s.pagarFactura( pFacturaIndice );
    }

    /**
     * Aumenta los fondos de un socio en la cantidad dada. <br>
     * <b>post: </b> Los fondos del socio aumentaron en el valor especificado.
     * @param pCedulaSocio La cédula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @param pValor Valor por el cual se desean aumentar los fondos. pValor >= 0.
     * @throws Exception Si no existe el socio, o si se excede el monto máximo permitido.
     */
    public void aumentarFondosSocio( String pCedulaSocio, double pValor ) throws Exception
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            throw new Exception( "No existe un socio con la cédula " + pCedulaSocio );
        }
        s.aumentarFondos( pValor );
    }

    // -----------------------------------------------------------------
    // Métodos de Extensión
    // -----------------------------------------------------------------

    /**
     * Extensión 1: Retorna el total de consumos (suma de las facturas) de un socio.<br>
     * <b>pre: </b> La lista de socios está inicializada.
     * @param pCedulaSocio La cédula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @return El total de los consumos del socio. Si el socio no tiene consumos retorna 0.
     * @throws Exception Si no existe un socio con la cédula dada.
     */
    public double darTotalConsumosSocio( String pCedulaSocio ) throws Exception
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            throw new Exception( "No existe un socio con la cédula " + pCedulaSocio );
        }

        double total = 0;
        for( Factura f : s.darFacturas( ) )
        {
            total = total + f.darValor( );
        }
        return total;
    }

    /**
     * Extensión 2: Indica si un socio puede ser eliminado del club. <br>
     * <b>pre: </b> La lista de socios está inicializada.
     * @param pCedulaSocio La cédula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @return true si el socio puede ser eliminado, false si es VIP, tiene facturas pendientes
     *         de pago o tiene más de un autorizado.
     * @throws Exception Si no existe un socio con la cédula dada.
     */
    public boolean sePuedeEliminarSocio( String pCedulaSocio ) throws Exception
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            throw new Exception( "No existe un socio con la cédula " + pCedulaSocio );
        }

        boolean puede = true;
        if( s.darTipo( ) == Tipo.VIP )
        {
            puede = false;
        }
        else if( !s.darFacturas( ).isEmpty( ) )
        {
            puede = false;
        }
        else if( s.darAutorizados( ).size( ) > 1 )
        {
            puede = false;
        }

        return puede;
    }
}