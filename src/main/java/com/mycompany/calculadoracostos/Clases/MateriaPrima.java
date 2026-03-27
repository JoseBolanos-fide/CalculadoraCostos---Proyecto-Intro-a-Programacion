/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.calculadoracostos.Clases;

/**
 *
 * @author jdbc3
 */
public class MateriaPrima {
    private int codigo_de_materia_prima;
    private String nombre_materia_prima;
    private double materia_prima_usada_por_unidad;
    private String medida_unidad_materia_prima;
    private double precio_materia_prima;
    private double unidades_materia_prima;
    private double costo_unitario_materia_prima;

    public MateriaPrima(int codigo_de_materia_prima, String nombre_materia_prima, double materia_prima_usada_por_unidad, String medida_unidad_materia_prima, double precio_materia_prima, double unidades_materia_prima, double costo_unitario_materia_prima) {
        this.codigo_de_materia_prima = codigo_de_materia_prima;
        this.nombre_materia_prima = nombre_materia_prima;
        this.materia_prima_usada_por_unidad = materia_prima_usada_por_unidad;
        this.medida_unidad_materia_prima = medida_unidad_materia_prima;
        this.precio_materia_prima = precio_materia_prima;
        this.unidades_materia_prima = unidades_materia_prima;
        this.costo_unitario_materia_prima = costo_unitario_materia_prima;
    }

    public int getCodigo_de_materia_prima() {
        return codigo_de_materia_prima;
    }

    public void setCodigo_de_materia_prima(int codigo_de_materia_prima) {
        this.codigo_de_materia_prima = codigo_de_materia_prima;
    }

    public String getNombre_materia_prima() {
        return nombre_materia_prima;
    }

    public void setNombre_materia_prima(String nombre_materia_prima) {
        this.nombre_materia_prima = nombre_materia_prima;
    }

    public double getMateria_prima_usada_por_unidad() {
        return materia_prima_usada_por_unidad;
    }

    public void setMateria_prima_usada_por_unidad(double materia_prima_usada_por_unidad) {
        this.materia_prima_usada_por_unidad = materia_prima_usada_por_unidad;
    }

    public String getMedida_unidad_materia_prima() {
        return medida_unidad_materia_prima;
    }

    public void setMedida_unidad_materia_prima(String medida_unidad_materia_prima) {
        this.medida_unidad_materia_prima = medida_unidad_materia_prima;
    }

    public double getPrecio_materia_prima() {
        return precio_materia_prima;
    }

    public void setPrecio_materia_prima(double precio_materia_prima) {
        this.precio_materia_prima = precio_materia_prima;
    }

    public double getUnidades_materia_prima() {
        return unidades_materia_prima;
    }

    public void setUnidades_materia_prima(double unidades_materia_prima) {
        this.unidades_materia_prima = unidades_materia_prima;
    }

    public double getCosto_unitario_materia_prima() {
        return costo_unitario_materia_prima;
    }

    public void setCosto_unitario_materia_prima(double costo_unitario_materia_prima) {
        this.costo_unitario_materia_prima = costo_unitario_materia_prima;
    }

    @Override
    public String toString() {
        return "Codigo de materia prima = " + codigo_de_materia_prima + "\n"
                + "Nombre de materia prima = " + nombre_materia_prima + "\n"
                + "Cantidad de materia prima usada por unidad = " + materia_prima_usada_por_unidad + "\n"
                + "Medida utilizada en la materia prima = " + medida_unidad_materia_prima + "\n"
                + "Precio de compra de la materia = " + precio_materia_prima + "\n"
                + "Unidades de materia prima comprada = " + unidades_materia_prima + "\n"
                + "Costo por unidad de materia prima = " + costo_unitario_materia_prima;
    }
}
