package progreso3.interfaces;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int opc;
        List<IAnimal> animales = new ArrayList<IAnimal>();

        do {
            menu();
            System.out.println("Ingrese una opcion: ");
            opc = Integer.parseInt(sc.nextLine());

            switch (opc){
                case 1: {
                    System.out.println("Ingrese nombre del perro: ");
                    String nombre = sc.nextLine();
                    animales.add(new Perro(nombre));
                    System.out.println("Perro registrado correctamente!");
                }break;

                case 2: {
                    System.out.println("Ingrese nombre del gato: ");
                    String nombre = sc.nextLine();
                    animales.add(new Gato(nombre));
                    System.out.println("Gato registrado correctamente!");
                }break;

                case 3: {
                    for (IAnimal a : animales){
                        Animal animal = (Animal) a;
                        System.out.println("Nombre: " + animal.getNombre());
                        System.out.println("Tipo: " + animal.tipoAnimal());
                        System.out.println("Sonido: " + a.comunicarse());
                    }
                }break;

                case 4: {
                    Iterator<IAnimal> it = animales.iterator();
                    while(it.hasNext()){
                        IAnimal a = it.next();
                        if(a instanceof Perro){
                            Animal animal = (Animal) a;
                            System.out.println("Nombre: " + animal.getNombre());
                            System.out.println("Sonido: " + a.comunicarse());
                        }
                    }
                }break;

                case 5: {
                    int i = 0;
                    while(i < animales.size()){
                        IAnimal a = animales.get(i);
                        if(a instanceof Gato){
                            Animal animal = (Animal) a;
                            System.out.println("Nombre: " + animal.getNombre());
                            System.out.println("Sonido: " + a.comunicarse());
                        }i++;
                    }
                }break;
            }
        }while(opc != 6);
        sc.close();
    }

    public static void menu(){
        System.out.println("1.Ingresar perro");
        System.out.println("2.Ingresar un gato");
        System.out.println("3.Imprimir animales");
        System.out.println("4.Mostrar perros");
        System.out.println("5.Mostrar gatos");
        System.out.println("6.Salir");
    }
}