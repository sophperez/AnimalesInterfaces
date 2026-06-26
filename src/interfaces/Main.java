package interfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<IAnimal> animales = new ArrayList<IAnimal>();
        int opcion;
        do {
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nombre del gato: ");
                    String nombreGato = sc.nextLine();

                    animales.add(new Gato(nombreGato));
                    System.out.println("Gato agregado correctamente.");
                    break;

                case 2:
                    System.out.print("Ingrese el nombre del perro: ");
                    String nombrePerro = sc.nextLine();

                    animales.add(new Perro(nombrePerro));
                    System.out.println("Perro agregado correctamente.");
                    break;

                case 3:
                    System.out.println("\n--- TODOS LOS ANIMALES ---");

                    for (IAnimal animal : animales) {
                        Animal a = (Animal) animal;

                        System.out.println(
                                "----------------" +
                                        "\nNombre: " + a.getNombre() +
                                        "\nTipo: " + a.tipoAnimal() +
                                        "\nSe comunica: " + a.comunicarse()
                        );
                    }
                    break;

                case 4:
                    System.out.println("\n--- GATOS ---");

                    for (IAnimal animal : animales) {
                        if (animal instanceof Gato) {
                            Animal a = (Animal) animal;

                            System.out.println(
                                    "----------------" +
                                            "\nNombre: " + a.getNombre() +
                                            "\nTipo: " + a.tipoAnimal() +
                                            "\nSe comunica: " + a.comunicarse()
                            );
                        }
                    }
                    break;

                case 5:
                    System.out.println("\n--- PERROS ---");

                    for (IAnimal animal : animales) {
                        if (animal instanceof Perro) {
                            Animal a = (Animal) animal;

                            System.out.println(
                                    "----------------" +
                                            "\nNombre: " + a.getNombre() +
                                            "\nTipo: " + a.tipoAnimal() +
                                            "\nSe comunica: " + a.comunicarse()
                            );
                        }
                    }
                    break;

                case 6:
                    System.out.println("Saliendo del programa.");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 6);

    }

    public static void mostrarMenu() {
        System.out.println("-------------------");
        System.out.println("1. Agregar gato");
        System.out.println("2. Agregar perro");
        System.out.println("3. Mostrar animales");
        System.out.println("4. Mostrar gatos");
        System.out.println("5. Mostrar perros");
        System.out.println("6. Salir");
        System.out.println("Seleccione una opción: ");
    }
}
