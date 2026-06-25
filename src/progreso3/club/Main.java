package progreso3.club;

import java.util.ArrayList;
import java.util.Scanner;
import progreso3.club.Socio.Tipo;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int op;
        Club c = new Club();

        do {
            System.out.println("1. Afiliar un socio al club.");
            System.out.println("2. Registrar una persona autorizada por un socio.");
            System.out.println("3. Pagar una factura.");
            System.out.println("4. Registrar un consumo en la cuenta de un socio");
            System.out.println("5. Aumentar fondos de la cuenta de un socio");
            System.out.println("6. Consultar el total de consumos de un socio");
            System.out.println("7. Verificar si se puede eliminar un socio");
            System.out.println("8. Salir");
            System.out.print("Ingrese una opcion: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1: {
                    System.out.print("Ingrese la cedula del socio: ");
                    String cedula = sc.nextLine();
                    System.out.print("Ingrese el nombre del socio: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese el tipo de suscripcion (VIP/REGULAR): ");
                    String tipoTexto = sc.nextLine();

                    try {
                        Tipo tipo = Tipo.valueOf(tipoTexto.toUpperCase());
                        c.afiliarSocio(cedula, nombre, tipo);
                        System.out.println("Socio afiliado con exito");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 2: {
                    System.out.print("Ingrese la cedula del socio: ");
                    String cedula = sc.nextLine();
                    System.out.print("Ingrese el nombre de la persona a autorizar: ");
                    String nombreAutorizado = sc.nextLine();

                    try {
                        c.agregarAutorizadoSocio(cedula, nombreAutorizado);
                        System.out.println("Autorizado registrado con exito");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 3: {
                    System.out.print("Ingrese la cedula del socio: ");
                    String cedula = sc.nextLine();

                    try {
                        ArrayList<Factura> facturas = c.darFacturasSocio(cedula);
                        if (facturas.isEmpty()) {
                            System.out.println("Este socio no tiene facturas pendientes de pago");
                        } else {
                            System.out.println("Facturas pendientes de pago:");
                            for (int i = 0; i < facturas.size(); i++) {
                                System.out.println(i + ". " + facturas.get(i));
                            }
                            System.out.print("Ingrese el numero de la factura a pagar: ");
                            int indice = Integer.parseInt(sc.nextLine());
                            c.pagarFacturaSocio(cedula, indice);
                            System.out.println("Factura pagada con exito");
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 4: {
                    System.out.print("Ingrese la cedula del socio: ");
                    String cedula = sc.nextLine();
                    System.out.print("Ingrese el nombre de quien realiza el consumo: ");
                    String nombreCliente = sc.nextLine();
                    System.out.print("Ingrese el concepto del consumo: ");
                    String concepto = sc.nextLine();
                    System.out.print("Ingrese el valor del consumo: ");
                    double valor = Double.parseDouble(sc.nextLine());

                    try {
                        c.registrarConsumo(cedula, nombreCliente, concepto, valor);
                        System.out.println("Consumo registrado con exito");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 5: {
                    System.out.print("Ingrese la cedula del socio: ");
                    String cedula = sc.nextLine();
                    System.out.print("Ingrese el valor a aumentar: ");
                    double valor = Double.parseDouble(sc.nextLine());

                    try {
                        c.aumentarFondosSocio(cedula, valor);
                        System.out.println("Fondos aumentados con exito");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 6: {
                    System.out.print("Ingrese la cedula del socio: ");
                    String cedula = sc.nextLine();

                    try {
                        double total = c.darTotalConsumosSocio(cedula);
                        System.out.println("El total de consumos del socio es: " + total);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 7: {
                    System.out.print("Ingrese la cedula del socio: ");
                    String cedula = sc.nextLine();

                    try {
                        boolean puede = c.sePuedeEliminarSocio(cedula);
                        if (puede) {
                            System.out.println("El socio si puede ser eliminado");
                        } else {
                            System.out.println("El socio no puede ser eliminado");
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 8: {
                    System.out.println("Gracias!");
                } break;

                default:
                    System.out.println("opcion invalida");
            }

        } while (op != 8);

    }
}
