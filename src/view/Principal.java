package view;
import controller.OperacoesController;

public class Principal {

    public static void main (String[] args) {
        OperacoesController m = new OperacoesController();

        int[] tamanho = {1000, 10000, 100000};

        for(int i : tamanho) {
            m.carregaVetor(i);
        }
    }
}
