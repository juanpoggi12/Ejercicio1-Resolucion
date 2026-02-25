package org.app.dto;

public class ProductoDTO {
    private int id;
    private String nombre;
    private int stock;
    private boolean esActivo;

    public ProductoDTO(){}
    public ProductoDTO(int id, String nombre, int stock, boolean esActivo) {
        this.id = id;
        this.nombre = nombre;
        this.stock = stock;
        this.esActivo = esActivo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public boolean isEsActivo() {
        return esActivo;
    }

    public void setEsActivo(boolean esActivo) {
        this.esActivo = esActivo;
    }

    @Override
    public String toString() {
        return "ProductoDTO{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", stock=" + stock +
                '}';
    }
}
