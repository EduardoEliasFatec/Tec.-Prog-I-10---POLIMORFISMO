
package br.edu.fatecpg.conversor.model;

public class Conversor {

    public double converter(double celsius) {
        return (celsius * 9/5) + 32;
    }

    public double converter(int km) {
        return km * 0.621;
    }

    public String converter(String texto) {
        return texto.toUpperCase();
    }
}
