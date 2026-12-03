package com.example.listacompra;

public class CategoriaSpinner {
    private String nombreCategoria;
    private int iconoResId;

    public CategoriaSpinner(String nombreCategoria, int iconoResId) {
        this.nombreCategoria = nombreCategoria;
        this.iconoResId = iconoResId;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public int getIconoResId() {
        return iconoResId;
    }
}