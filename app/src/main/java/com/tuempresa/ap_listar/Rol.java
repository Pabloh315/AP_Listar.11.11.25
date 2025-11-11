package com.tuempresa.ap_listar;

public class Rol {

    private int id;
    private String nombre;
    private String descripcion;


    //constructor vacio
    public Rol(){}

        //constructor con todos los campos de la tabla

        public Rol(int id, String nombre, String descripcion) {
            this.id = id;
            this.nombre = nombre;
            this.descripcion = descripcion;
    }

    //Cosntructor sin la llave primaria
    public Rol(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }
}
