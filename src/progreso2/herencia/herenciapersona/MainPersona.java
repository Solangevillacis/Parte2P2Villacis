package progreso2.herencia.herenciapersona;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class MainPersona {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String cedula=null, nombre=null, universidad=null, carrera=null, tesis=null, especialidad=null;
        int horas, opc;
        List<persona> listado = new ArrayList<persona>();

        do {
            menu();
            System.out.println("Ingrese una opcion: ");
            opc = Integer.parseInt(sc.nextLine());
            switch (opc){
                case 1: {
                    System.out.println("Ingrese cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese universidad: ");
                    universidad = sc.nextLine();
                    System.out.println("Ingrese carrera: ");
                    carrera = sc.nextLine();
                    listado.add(new AlumnoPregrado(cedula, nombre, universidad, carrera));
                }break;

                case 2: {
                    System.out.println("Ingrese cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese universidad: ");
                    universidad = sc.nextLine();
                    System.out.println("Ingrese tesis: ");
                    tesis = sc.nextLine();
                    listado.add(new AlumnoMagister(cedula, nombre, universidad, tesis));
                }break;

                case 3: {
                    System.out.println("Ingrese cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese especialidad: ");
                    especialidad = sc.nextLine();
                    System.out.println("Ingrese horas: ");
                    horas = Integer.parseInt(sc.nextLine());
                    listado.add(new ProfesorHora(cedula, nombre, especialidad, horas));
                }break;

                case 4:{
                    for (persona p:listado){
                        System.out.println(p);
                    }
                }break;

                case 5: {
                    for (persona p:listado) {
                        if(p instanceof AlumnoPregrado)
                            System.out.println(p);
                    }
                }break;

                case 6: {
                    Iterator<persona> it = listado.iterator();
                    while(it.hasNext()){
                        persona p = it.next();
                        if(p instanceof AlumnoMagister)
                            System.out.println(p);
                    }
                }break;

                case 7: {
                    int i = 0;
                    while(i < listado.size()){
                        persona p = listado.get(i);
                        if(p instanceof ProfesorHora)
                            System.out.println(p);
                        i++;
                    }
                }break;

                case 8: {
                    System.out.println("Ingrese el valor por hora: ");
                    double valorHora = Double.parseDouble(sc.nextLine());
                    double totalNomina = 0;
                    for(int i = 0; i < listado.size(); i++){
                        persona p = listado.get(i);
                        if(p instanceof ProfesorHora){
                            ProfesorHora ph = (ProfesorHora) p;
                            double sueldo = ph.getHoras() * valorHora;
                            totalNomina += sueldo;
                            System.out.println("Cedula: " + ph.getCedula());
                            System.out.println("Nombre: " + ph.getNombre());
                            System.out.println("Horas: " + ph.getHoras());
                            System.out.println("Sueldo a pagar: $" + sueldo);
                        }
                    }
                    System.out.println("Total nomina: $" + totalNomina);
                }break;
            }
        }while(opc !=9);
        sc.close();
    }
    public static void menu(){
        System.out.println("1. Ingresar alumno pregrado");
        System.out.println("2. Ingresar alumno maestria");
        System.out.println("3. Ingresar profesor hora");
        System.out.println("4. Mostrar listado");
        System.out.println("5. Mostrar alumno pregrado");
        System.out.println("6. Mostrar alumno maestria");
        System.out.println("7. Mostrar profesor hora");
        System.out.println("8. Pagar nomina");
        System.out.println("9. Salir");
    }
}
//for normal , iterator , while

