
package br.edu.fatecpg.pagamentos.view;

import br.edu.fatecpg.pagamentos.model.Pagamento;
import br.edu.fatecpg.pagamentos.model.PagamentoBoleto;
import br.edu.fatecpg.pagamentos.model.PagamentoCartao;

public class Main {

    public static void main(String[] args) {

        Pagamento p1 = new PagamentoCartao();
        Pagamento p2 = new PagamentoBoleto();

        p1.processarPagamento();
        p2.processarPagamento();

        System.out.println("\nO polimorfismo permite usar a mesma referência para executar comportamentos diferentes.");
    }
}
