
package br.edu.fatecpg.produto.view;

import br.edu.fatecpg.produto.model.Produto;

public class Main {

    public static void main(String[] args) {

        Produto p1 = new Produto("Mouse");
        Produto p2 = new Produto("Teclado", 150);
        Produto p3 = new Produto("Monitor", 1200, 5);

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        System.out.println("\nA sobrecarga de construtores facilita criar objetos com diferentes informações.");
    }
}
