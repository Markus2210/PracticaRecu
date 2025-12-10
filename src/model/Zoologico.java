/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 *
 * @author marco
 * @param <T>
 */
public class Zoologico<T extends CSVSerializable> {

    List<T> lista = new ArrayList<>();

    public void agregar(T elemento) {
        Objects.requireNonNull(elemento, "Elemento nulo");
        lista.add(elemento);
    }
    
    public void eliminar(int indice){
        validarIndice(indice);
        lista.remove(indice);
    }
    
     private void validarIndice(int indice) {
        if (indice < 0 || indice >= lista.size()) {
            throw new IndexOutOfBoundsException("Indice fuera de rango");
        }
    }
     
     public void obtenerElementos(int indice){
         validarIndice(indice);
         lista.get(indice);
     }
     
      public List<T> filtrar(Predicate<T> criterio) {
        List<T> filtrada = new ArrayList<>();
        for (T item : lista) {
            if (criterio.test(item)) {
                filtrada.add(item);
            }
        }
        return filtrada;
    }

      public void paraCadaElemento(Consumer<T> accion){
          for (T item : lista) {
            accion.accept(item);
        }
      }
      
      public void ordenar() {
        lista.sort((Comparator<T>) Comparator.naturalOrder());
    }


     public void ordenar(Comparator<T> comparador) {
        lista.sort(comparador);
    }
     
      public void guardarEnCSV(String path){

        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(path))) {

            escritor.write(Animal.toHeaderCSV());
            for (T v : lista) {
                escritor.write(v.toCSV());
            }
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void cargarDesdeCSV(String path, Function<String, T> charge){
       lista.clear();
        try (BufferedReader lector = new BufferedReader(new FileReader(path))) {
            String linea;
            lector.readLine();

            while ((linea = lector.readLine()) != null) {
                if (!linea.isEmpty()) {
                    lista.add(charge.apply(linea));
                }
            }
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void guardarEnArchivo(String path){
        try (ObjectOutputStream serializador = new ObjectOutputStream(new FileOutputStream(path))) {
            serializador.writeObject(lista);
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void cargarDesdeArchivo(String path) {
        lista.clear();
        try (ObjectInputStream deser = new ObjectInputStream(new FileInputStream(path))) {
            lista = (List<T>) deser.readObject();
        } catch (IOException | ClassNotFoundException ex) {
            System.out.println(ex.getMessage());
        }

    }
      
}
