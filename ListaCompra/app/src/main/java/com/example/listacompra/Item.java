package com.example.listacompra;

public class Item {

    private int imagen;
    private String nombre;
    private String cantidad;

    public Item(int imagen, String nombre, String cantidad) {
        this.imagen = imagen;
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public int getImagen() {
        return imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCantidad() {
        return cantidad;
    }
}
