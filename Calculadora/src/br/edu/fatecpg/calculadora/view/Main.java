
package br.edu.fatecpg.calculadora.view;

import br.edu.fatecpg.calculadora.model.Calculadora;

public class Main {

    public static void main(String[] args) {

        Calculadora c = new Calculadora();

        System.out.println(c.somar(10, 20));
        System.out.println(c.somar(10, 20, 30));
        System.out.println(c.somar(5.5, 2.5));

        System.out.println("\nSobrecarga permite criar métodos com o mesmo nome e parâmetros diferentes.");
    }
}
