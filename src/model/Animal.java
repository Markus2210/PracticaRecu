/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author marco
 */
public class Animal implements Comparable<Animal>, CSVSerializable {

    private int id;
    private String nombre;
    private String especie;
    private TipoAlimentacion alimentacion;

    public Animal(int id, String nombre, String especie, TipoAlimentacion alimentacion) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.alimentacion = alimentacion;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public TipoAlimentacion getAlimentacion() {
        return alimentacion;
    }

    @Override
    public String toString() {
        return "Animal ->" + "id: " + id + " | nombre: " + nombre + " | especie: " + especie + " | alimentacion: " + alimentacion;
    }

    @Override
    public int compareTo(Animal o) {
        return Integer.compare(getId(), o.getId());
    }

    @Override
    public String toCSV() {
        return id + "," + nombre + "," + especie + "," + alimentacion + "\n";
    }

    public static String toHeaderCSV(){
        return "id,nombre,especie,almentacion";
    }    
    
    public static Animal fromCSV(String item) {
        item = item.substring(0, item.length());
        String[] datos = item.split(",");
        return new Animal(Integer.parseInt(datos[0]), datos[1], datos[2], TipoAlimentacion.valueOf(datos[3]));
    }
}

