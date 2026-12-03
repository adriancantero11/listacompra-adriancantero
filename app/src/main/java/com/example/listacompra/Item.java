package com.example.listacompra;

public class Item {
    private String nombre;
    private String cantidad;
    private int imagenResId;

    public Item(String nombre, String cantidad, int imagenResId) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.imagenResId = imagenResId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCantidad() {
        return cantidad;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    public int getImagenResId() {
        return imagenResId;
    }

    public void setImagenResId(int imagenResId) {
        this.imagenResId = imagenResId;
    }
}