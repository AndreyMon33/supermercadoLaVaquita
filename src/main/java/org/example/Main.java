package org.example;

import java.util.ArrayList;
import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        ArrayList<HashMap<String,Object>>empleados=new ArrayList<>();
        ArrayList<HashMap<String,Object>>productos=new ArrayList<>();

        HashMap<String,Object>empleadoUno=new HashMap<>();
        empleadoUno.put("ID", 1);
        empleadoUno.put("Nombre", "Zoldado Zarbon");
        empleadoUno.put("Cargo", "Bodega");
        empleadoUno.put("Salario",1200000);

        HashMap<String,Object>empleadoDos=new HashMap<>();
        empleadoDos.put("ID", 2);
        empleadoDos.put("Nombre", "Zoldado Dodoria");
        empleadoDos.put("Cargo", "Cajero");
        empleadoDos.put("Salario",1000000);

        HashMap<String,Object>empleadoTres=new HashMap<>();
        empleadoTres.put("ID", 3);
        empleadoTres.put("Nombre", "Zoldado Ricon");
        empleadoTres.put("Cargo", "Atención al cliente");
        empleadoTres.put("Salario",1400000);

        HashMap<String,Object>empleadoCuatro=new HashMap<>();
        empleadoCuatro.put("ID", 4);
        empleadoCuatro.put("Nombre", "Emperador Freezer");
        empleadoCuatro.put("Cargo", "Supervisor");
        empleadoCuatro.put("Salario",3000000);

        HashMap<String,Object>empleadoCinco=new HashMap<>();
        empleadoCinco.put("ID", 5);
        empleadoCinco.put("Nombre", "Zoldado Andrey");
        empleadoCinco.put("Cargo", "Gerente general");
        empleadoCinco.put("Salario",4000000);

        HashMap<String,Object>productoUno=new HashMap<>();
        productoUno.put("ID",1);
        productoUno.put("Nombre","La tierra");
        productoUno.put("Precio Unitario",10000000);
        productoUno.put("Cantidad en bodega",2);


        HashMap<String,Object>productoDos=new HashMap<>();
        productoUno.put("ID",2);
        productoUno.put("Nombre","Marte");
        productoUno.put("Precio Unitario",9000000);
        productoUno.put("Cantidad en bodega",4);


        HashMap<String,Object>productoTres=new HashMap<>();
        productoUno.put("ID",3);
        productoUno.put("Nombre","Jupiter");
        productoUno.put("Precio Unitario",12000000);
        productoUno.put("Cantidad en bodega",3);


        HashMap<String,Object>productoCuatro=new HashMap<>();
        productoUno.put("ID",4);
        productoUno.put("Nombre","Urano");
        productoUno.put("Precio Unitario",11000000);
        productoUno.put("Cantidad en bodega",8);


        HashMap<String,Object>productoCinco=new HashMap<>();
        productoUno.put("ID",5);
        productoUno.put("Nombre","Pluton");
        productoUno.put("Precio Unitario",2000000);
        productoUno.put("Cantidad en bodega",20);

        empleados.add(empleadoUno);
        empleados.add(empleadoDos);
        empleados.add(empleadoTres);
        empleados.add(empleadoCuatro);
        empleados.add(empleadoCinco);

        productos.add(productoUno);
        productos.add(productoDos);
        productos.add(productoTres);
        productos.add(productoCuatro);
        productos.add(productoCinco);

        System.out.println(empleados);
        System.out.println(productos);
    }
}
