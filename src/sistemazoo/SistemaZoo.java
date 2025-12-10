/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemazoo;

import config.RutaArchivos;
import model.Animal;
import model.TipoAlimentacion;
import model.Zoologico;

/**
 *
 * @author marco
 */
public class SistemaZoo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            // Crear un zoológico de animales
            Zoologico<Animal> zoologico = new Zoologico<>();
            zoologico.agregar(new Animal(1, "Leon", "Panthera leo",
                    TipoAlimentacion.CARNIVORO));
            zoologico.agregar(new Animal(2, "Elefante", "Loxodonta",
                    TipoAlimentacion.HERBIVORO));
            zoologico.agregar(new Animal(3, "Oso", "Ursus arctos",
                    TipoAlimentacion.OMNIVORO));
            zoologico.agregar(new Animal(4, "Zorro", "Vulpes vulpes",
                    TipoAlimentacion.CARNIVORO));
            zoologico.agregar(new Animal(5, "Gorila", "Gorilla gorilla",
                    TipoAlimentacion.OMNIVORO));
            // Mostrar todos los animales en el zoológico
            System.out.println("Inventario de animales:");
            zoologico.paraCadaElemento(animal -> System.out.println(animal));
            // Filtrar animales por tipo de alimentación CARNIVORO
            System.out.println("\nAnimales CARNIVOROS:");
            zoologico.filtrar(animal -> animal.getAlimentacion() == TipoAlimentacion.CARNIVORO)
                    .forEach(animal -> System.out.println(animal));
            
            // Filtrar animales cuyo nombre contiene "León"
            System.out.println("\nAnimales cuyo nombre contiene 'Leon':");
            zoologico.filtrar((animal -> animal.getNombre().contains("Leon")))
                    .forEach(animal -> System.out.println(animal));
            // Ordenar animales de manera natural (por id)
            System.out.println("\nAnimales ordenados de manera natural (por id):");
            zoologico.ordenar();
            zoologico.paraCadaElemento(animal -> System.out.println(animal));
            // Ordenar animales por nombre utilizando un Comparator
            System.out.println("\nAnimales ordenados por nombre:");
            zoologico.ordenar((animal1, animal2) -> animal1.getNombre().compareTo(animal2.getNombre()));
            zoologico.paraCadaElemento(animal -> System.out.println(animal));
            // Guardar el zoológico en un archivo binario
            zoologico.guardarEnArchivo(RutaArchivos.getRutaBINString());
            // Cargar el zoológico desde el archivo binario
            Zoologico<Animal> zoologicoCargado = new Zoologico<>();
            zoologicoCargado.cargarDesdeArchivo(RutaArchivos.getRutaBINString());
            System.out.println("\nAnimales cargados desde archivo binario:");
            zoologicoCargado.paraCadaElemento(animal -> System.out.println(animal));
            // Guardar el zoológico en un archivo CSV
            zoologico.guardarEnCSV(RutaArchivos.getRutaCSVString());
            // Cargar el zoológico desde el archivo CSV
            zoologicoCargado.cargarDesdeCSV(RutaArchivos.getRutaCSVString(), linea
                    -> Animal.fromCSV(linea));
            System.out.println("\nAnimales cargados desde archivo CSV:");
            zoologicoCargado.paraCadaElemento(animal -> System.out.println(animal));
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

    }

}
