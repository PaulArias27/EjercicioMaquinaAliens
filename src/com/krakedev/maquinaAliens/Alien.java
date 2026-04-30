package com.krakedev.maquinaAliens;

public class Alien {

    // atributos
    private int tamanio;
    private String color;
    private int numeroOjos;
    private int numeroBrazos;
    private int numeroPies;
    private double precioExtremidad;
    private double precioOjo;
    private double precioCuerpo;

    // constructor
    public Alien(int tamanio, String color){
        if (tamanio < 5 ){
            this.tamanio = 5;
        }else if(tamanio > 30){
            this.tamanio = 30;
        }else{
            this.tamanio = tamanio;
        }
        this.color = color;

        this.precioCuerpo = this.tamanio * 0.2;
        this.precioExtremidad = this.tamanio * 0.1;
        this.precioOjo = this.tamanio * 0.05;
    }

    // metodos getters
    public int getTamanio() {
        return tamanio;
    }

    public String getColor() {
        return color;
    }

    public int getNumeroOjos() {
        return numeroOjos;
    }

    public int getNumeroBrazos() {
        return numeroBrazos;
    }

    public int getNumeroPies() {
        return numeroPies;
    }

    public double getPrecioExtremidad() {
        return precioExtremidad;
    }

    public double getPrecioOjo() {
        return precioOjo;
    }

    public double getPrecioCuerpo() {
        return precioCuerpo;
    }

    //metodo imprimir 
    public void imprimir(){
        String mensaje = "TAMAÑO: " + this.tamanio + "\n" +
                         "COLOR: " + this.color + "\n" +
                         "NUMERO DE OJOS: " + this.numeroOjos + "\n" +
                         "NUMERO DE BRAZOS: " + this.numeroBrazos + "\n" +
                         "NUMERO DE PIES: " + this.numeroPies + "\n" +
                         "PRECIO POR EXTREMIDAD: " + this.precioExtremidad + "\n" +
                         "PRECIO POR OJO: " + this.precioOjo + "\n" +
                         "PRECIO POR CUERPO: " + this.precioCuerpo;
        System.out.println(mensaje);
    }
}
