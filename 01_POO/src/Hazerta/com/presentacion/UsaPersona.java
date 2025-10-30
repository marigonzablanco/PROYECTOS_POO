package Hazerta.com.presentacion;

import Hazerta.com.modelo.Persona;

public class UsaPersona {
    public static void main(String[] args) {
        Persona p1 =new Persona();
        p1.dni = 78787878;
        p1.nombre = "Carmen";
        p1.direccion = "calle nueva";
        System.out.println(p1.dni);
        System.out.println(p1.nombre);
        System.out.println(p1.direccion);


        Persona p2 = new Persona();
        p2.dni = 78787878;
        p2.nombre = "Carmen Nueva";
        p2.direccion = "calle nueva otra vez";
        System.out.println(p2.dni);
        System.out.println(p2.nombre);
        System.out.println(p2.direccion);
;    }
}
