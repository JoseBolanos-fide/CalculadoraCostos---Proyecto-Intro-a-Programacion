/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadoracostos;

import com.mycompany.calculadoracostos.Clases.MateriaPrima;
import com.mycompany.calculadoracostos.Clases.Producto;
import javax.swing.JOptionPane;

/**
 *
 * @author jdbc3
 */
public class CalculadoraCostos {
    
    public static Producto[] productos = new Producto[20];
    public static int contador = 0;
    
    public static MateriaPrima[] materiasPrimas = new MateriaPrima[20];
    public static int contadormateria = 0;

    public static void main(String[] args) {
        
        productos[contador++] = new Producto(1, "Mesa", 50);
        
        int opcion = 0;
        
        do{
            String opciones[] = {"Agregar un producto","Mostrar todos los productos","Editar un producto", "Gestion de Materias Primas","Calcular costos de un producto","Eliminar producto","Salir"};
            opcion = JOptionPane.showOptionDialog(null, "Seleccione una opcion del menu",
                                                "Sistema de Calculo de Costos para Pymes", JOptionPane.DEFAULT_OPTION,
                                                JOptionPane.QUESTION_MESSAGE,null,opciones, opciones[0]);
            
            switch(opcion){
                case 0:
                    agregarProducto();
                    break;
                case 1:
                    mostrarProducto();
                    break;
                case 2:
                    editarProducto();
                    break;
                case 3:
                    gestionarProducto();
                    break;
                case 4:
                    calcularProducto();
                    break;
                case 5:
                    eliminarProducto();
                    break;
            }
        
        } while (opcion != 6);
    }
    
    public static void agregarProducto() {
        if (contador < productos.length) {
        
            int codigo = contador + 1;
            String nombre_producto = JOptionPane.showInputDialog("Nombre del producto: ");
            double costo_por_unidad_producto = 0;
            
            productos[contador++] = new Producto(codigo, nombre_producto, costo_por_unidad_producto);
            JOptionPane.showMessageDialog(null, "Producto agregado correctamente");
            
        } else {
            JOptionPane.showMessageDialog(null, "Capacidad maxima de especies superada");
        }
    }
    
    public static void mostrarProducto() {
        if(contador == 0){
            JOptionPane.showMessageDialog(null, "No hay productos registrados");
            return;
        }
        
        String info = "Lista de productos: \n";
        for (int i = 0; i < contador; i++) {
            info += productos[i].toString();
            info += "\n";
            info += "---------------------------";
            info += "\n";
            
        }
        JOptionPane.showMessageDialog(null, info);
    }
    
    public static void editarProducto() {
        int codigoABuscar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo a buscar"));
        Producto productoAEditar = null;
        for (int i = 0; i < contador; i++) {
            if(productos[i].getCodigo_de_producto()== codigoABuscar) {
                productoAEditar = productos[i];
                break;
            }
        }
        
        if (productoAEditar != null) {
            
        String nombre_producto = JOptionPane.showInputDialog("Nuevo nombre del producto: ");
            productoAEditar.setNombre_producto(nombre_producto);
            JOptionPane.showMessageDialog(null, "Nombre de producto actualizado \n\n" + productoAEditar.toString());
    
        } else {
            JOptionPane.showMessageDialog(null, "El producto no se encuentra registrado");
        }
    }
    
    public static void gestionarProducto() {
        int codigoABuscar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo a buscar"));
        Producto productoAEditar = null;
        for (int i = 0; i < contador; i++) {
            if(productos[i].getCodigo_de_producto()== codigoABuscar) {
                productoAEditar = productos[i];
                break;
            }
        }
        
        if (productoAEditar != null) {
            
        materiasPrimas[contador++] = new MateriaPrima(1, "madera", 5, "kg", 10000, 100, 0);
        
        int opcion = 0;
        
        do{
            String opciones[] = {"Agregar materia prima","Mostrar todas las materias primas","Editar una materias prima","Eliminar materia prima","Salir"};
            opcion = JOptionPane.showOptionDialog(null, "Seleccione una opcion del menu",
                                                "Sistema de Gestion de Materias Primas", JOptionPane.DEFAULT_OPTION,
                                                JOptionPane.QUESTION_MESSAGE,null,opciones, opciones[0]);
            
            switch(opcion){
                case 0:
                    agregarMateriaPrima();
                    break;
                case 1:
                    mostrarMateriaPrima();
                    break;
                case 2:
                    editarMateriaPrima();
                    break;
                case 3:
                    eliminarMateriaPrima();
                    break;
            }
            
        } while (opcion != 4);
    
        }
        
        else {
            JOptionPane.showMessageDialog(null, "El producto no se encuentra registrado");
        }
    }
    
    public static void calcularProducto() {
        int codigoABuscar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo a buscar"));
        Producto productoACalcular = null;
        for (int i = 0; i < contador; i++) {
            if(productos[i].getCodigo_de_producto()== codigoABuscar) {
                productoACalcular = productos[i];
                break;
            }
        }
        
        if (productoACalcular != null) {
            
        int unidades_por_producir = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de unidades a producir"));
        double porcentaje_de_ganancia = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el porcentaje de ganancia deseado en decimal:(50% = 0.50)"));
        double costos_por_venta = productoACalcular.getCosto_por_unidad_producto() * unidades_por_producir;
        double producto_con_ganancia_unidad = productoACalcular.getCosto_por_unidad_producto() + (productoACalcular.getCosto_por_unidad_producto() * porcentaje_de_ganancia);
        double producto_con_ganancia_venta = producto_con_ganancia_unidad * unidades_por_producir;
        
        JOptionPane.showMessageDialog(null, "Codigo de producto = " + productoACalcular.getCodigo_de_producto() + "\n"
                + "Nombre de producto = " + productoACalcular.getNombre_producto() + "\n"
                + "Costo por unidad producto = " + productoACalcular.getCosto_por_unidad_producto() + "\n"
                + "Unidades a producir = " + unidades_por_producir + "\n" 
                + "Porcentaje de ganancia a calcular = " + porcentaje_de_ganancia + "\n"
                + "Costo de produccion total por venta = " + costos_por_venta + "\n"
                + "Producto unitario con ganancia incluida = " + producto_con_ganancia_unidad + "\n"
                + "Producto total con ganancia incluida = " + producto_con_ganancia_venta);
        
    
        } else {
            JOptionPane.showMessageDialog(null, "El producto no se encuentra registrado");
        }
    }
    
    public static void eliminarProducto() {
        int indice = -1;
        int codigoABuscar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo a buscar"));
        
        for (int i = 0; i < contador; i++) {
            if(productos[i].getCodigo_de_producto()== codigoABuscar) {
                indice = i;
                break;
            }
        }
        if (indice == -1) {
            JOptionPane.showMessageDialog(null, "El producto no se encuentra registrado");
            return;
        }
        for (int i = indice; i < contador - 1; i++) {
            productos[i] = productos[i+1];
        }
        productos[contador - 1] = null;
        contador--;
        
        JOptionPane.showMessageDialog(null, "El producto se elimino correctamente");
    }
    
    
    public static void agregarMateriaPrima() {
        if (contadormateria < materiasPrimas.length) {
        
            int codigo = contadormateria + 1;
            String nombre_materia_prima = JOptionPane.showInputDialog("Nombre de la materia prima: ");
            double materia_prima_usada_por_unidad = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la cantidad de materia prima usada por unidad: "));
            String medida_unidad_materia_prima = JOptionPane.showInputDialog("Ingrese la unidad de medida de la materia prima: (kg, gr, ml, mts) ");
            double precio_materia_prima = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el precio de compra de la materia prima al por mayor: "));
            double unidades_materia_prima = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el numero de unidades de materia prima compradas al por mayor: "));
            double costo_unitario_materia_prima = precio_materia_prima / unidades_materia_prima;
            
            materiasPrimas[contadormateria++] = new MateriaPrima(contadormateria, nombre_materia_prima, materia_prima_usada_por_unidad, medida_unidad_materia_prima, precio_materia_prima, unidades_materia_prima, costo_unitario_materia_prima);
            JOptionPane.showMessageDialog(null, "Materia prima agregada correctamente");
            
        } else {
            JOptionPane.showMessageDialog(null, "Capacidad maxima de materias primas");
        }
    }
    
    public static void mostrarMateriaPrima() {
        if(contadormateria == 0){
            JOptionPane.showMessageDialog(null, "No hay materias primas registradas");
            return;
        }
        
        String info = "Lista de materias primas: \n";
        for (int i = 0; i < contadormateria; i++) {
            info += materiasPrimas[i].toString();
            info += "\n";
            info += "---------------------------";
            info += "\n";
            
        }
        JOptionPane.showMessageDialog(null, info);
    }
    
    public static void editarMateriaPrima() {
        int codigoABuscar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo a buscar"));
        MateriaPrima materiaAEditar = null;
        for (int i = 0; i < contadormateria; i++) {
            if(materiasPrimas[i].getCodigo_de_materia_prima()== codigoABuscar) {
                materiaAEditar = materiasPrimas[i];
                break;
            }
        }
        
        if (materiaAEditar != null) {
            
        int opcion = 0;
        
        do{
            String opciones[] = {"Editar nombre de materia prima","Editar materia prima usada por unidad","Editar medida de unidades de la materia prima", "Editar precio materia prima al por mayor","Editar cantidad de unidades de la materia prima al por mayor","Salir"};
            opcion = JOptionPane.showOptionDialog(null, "Seleccione una opcion del menu",
                                                "Editar una especie marina registrada", JOptionPane.DEFAULT_OPTION,
                                                JOptionPane.QUESTION_MESSAGE,null,opciones, opciones[0]);
            
            switch(opcion){
                case 0:
                    editarNombreMateriaPrima(materiaAEditar);
                    break;
                case 1:
                    editarMateriaPrima_por_unidad(materiaAEditar);
                    break;
                case 2:
                    editarMateriaPrima_medida_unidades(materiaAEditar);
                    break;
                case 3:
                    editarMateriaPrima_precio_total(materiaAEditar);
                    break;
                case 4:
                    editarMateriaPrima_unidades_total(materiaAEditar);
                    break;
            }
        
        } while (opcion != 5);
    
        } else {
            JOptionPane.showMessageDialog(null, "La materia prima no se encuentra registrada");
        }
    }
    
    public static void editarNombreMateriaPrima(MateriaPrima materiaAEditar) {
            String nombre_materia_prima = JOptionPane.showInputDialog("Nuevo nombre de la materia prima: ");
            materiaAEditar.setNombre_materia_prima(nombre_materia_prima);
            JOptionPane.showMessageDialog(null, "Materia prima actualizada \n\n" + materiaAEditar.toString());
        }
    
    public static void editarMateriaPrima_por_unidad(MateriaPrima materiaAEditar) {
            double materia_prima_usada_por_unidad = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nueva cantidad de materia prima usada por unidad: "));
            materiaAEditar.setMateria_prima_usada_por_unidad(materia_prima_usada_por_unidad);
            JOptionPane.showMessageDialog(null, "Especie marina actualizada \n\n" + materiaAEditar.toString());
        }
    
    public static void editarMateriaPrima_medida_unidades(MateriaPrima materiaAEditar) {
            String medida_unidad_materia_prima = JOptionPane.showInputDialog("Ingrese la nueva unidad de medida de la materia prima: (kg, gr, ml, mts) ");
            materiaAEditar.setMedida_unidad_materia_prima(medida_unidad_materia_prima);
            JOptionPane.showMessageDialog(null, "Materia prima actualizada \n\n" + materiaAEditar.toString());
        }
    
    public static void editarMateriaPrima_precio_total(MateriaPrima materiaAEditar) {
            double precio_materia_prima = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el nuevo precio de compra de la materia prima al por mayor: "));
            materiaAEditar.setPrecio_materia_prima(precio_materia_prima);
            JOptionPane.showMessageDialog(null, "Especie marina actualizada \n\n" + materiaAEditar.toString());
        }
    
    public static void editarMateriaPrima_unidades_total(MateriaPrima materiaAEditar) {
            double unidades_materia_prima = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el nuevo numero de unidades de materia prima compradas al por mayor: "));
            materiaAEditar.setUnidades_materia_prima(unidades_materia_prima);
            JOptionPane.showMessageDialog(null, "Especie marina actualizada \n\n" + materiaAEditar.toString());
        }
    

    public static void eliminarMateriaPrima() {
        int indice = -1;
        int codigoABuscar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo a buscar"));
        
        for (int i = 0; i < contadormateria; i++) {
            if(materiasPrimas[i].getCodigo_de_materia_prima()== codigoABuscar) {
                indice = i;
                break;
            }
        }
        if (indice == -1) {
            JOptionPane.showMessageDialog(null, "La materia primas no se encuentra registrada");
            return;
        }
        for (int i = indice; i < contadormateria - 1; i++) {
            materiasPrimas[i] = materiasPrimas[i+1];
        }
        materiasPrimas[contadormateria - 1] = null;
        contadormateria--;
        
        JOptionPane.showMessageDialog(null, "La materia prima se elimino correctamente");
    }
    
}
