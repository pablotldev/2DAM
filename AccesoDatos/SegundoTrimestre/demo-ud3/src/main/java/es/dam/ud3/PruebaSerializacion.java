package es.dam.ud3;

import es.dam.ud3.model.Producto;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class PruebaSerializacion {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Producto p = new Producto(1, "Teclado");
        p.setCategorias(new String[] { "informática", "oficina" });
        p.setStock(10);
        p.addPropertyChangeListener(evt -> System.out.println("Oyente: " + evt.getNewValue()));

        // Guardar
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("producto.jpg"))) {
            out.writeObject(p);
        }

        // Recuperar
        Producto leido;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("producto.jpg"))) {
            leido = (Producto) in.readObject();
        }

        System.out.println("Original:   " + p + " | modificado=" + p.isModificado());
        System.out.println("Recuperado: " + leido + " | modificado=" + leido.isModificado());

        System.out.println("Cambio el stock del recuperado...");
        leido.setStock(5); // ¿sale el oyente?
        System.out.println("Cambio el stock del original...");
        p.setStock(5);
    }
}