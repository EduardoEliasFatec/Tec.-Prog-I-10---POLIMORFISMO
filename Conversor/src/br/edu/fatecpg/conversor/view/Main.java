
package br.edu.fatecpg.conversor.view;

import br.edu.fatecpg.conversor.model.Conversor;

public class Main {

    public static void main(String[] args) {

        Conversor c = new Conversor();

        System.out.println(c.converter(30.0));
        System.out.println(c.converter(10));
        System.out.println(c.converter("java"));

        System.out.println("\nA sobrecarga permite utilizar o mesmo método com diferentes tipos de parâmetros.");
    }
}
