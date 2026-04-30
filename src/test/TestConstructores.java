package test;

import com.krakedev.maquinaAliens.Alien;

public class TestConstructores {
    public static void main(String[] args) {
        Alien alien1 = new Alien(10, "green");
        Alien alien2 = new Alien(5, "black");
        Alien alien3 = new Alien(50, "red");
        Alien alien4 = new Alien(4, "blue");

        alien1.imprimir();
        System.out.println("-------------------");
        alien2.imprimir();
        System.out.println("-------------------");
        alien3.imprimir();
        System.out.println("-------------------");
        alien4.imprimir();
    }
    
}
