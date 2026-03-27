/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.calculadoracostos.Clases;

/**
 *
 * @author jdbc3
 */
public class Producto {
    private int codigo_de_producto;
    private String nombre_producto;
    private double costo_por_unidad_producto;

    public Producto(int codigo_de_producto, String nombre_producto, double costo_por_unidad_producto) {
        this.codigo_de_producto = codigo_de_producto;
        this.nombre_producto = nombre_producto;
        this.costo_por_unidad_producto = costo_por_unidad_producto;
    }

    public int getCodigo_de_producto() {
        return codigo_de_producto;
    }

    public void setCodigo_de_producto(int codigo_de_producto) {
        this.codigo_de_producto = codigo_de_producto;
    }

    public String getNombre_producto() {
        return nombre_producto;
    }

    public void setNombre_producto(String nombre_producto) {
        this.nombre_producto = nombre_producto;
    }

    public double getCosto_por_unidad_producto() {
        return costo_por_unidad_producto;
    }

    public void setCosto_por_unidad_producto(double costo_por_unidad_producto) {
        this.costo_por_unidad_producto = costo_por_unidad_producto;
    }

    @Override
    public String toString() {
        return "Codigo de producto = " + codigo_de_producto + "\n"
                + "Nombre de producto = " + nombre_producto + "\n"
                + "Costo por unidad producto = " + costo_por_unidad_producto;
    }
}
