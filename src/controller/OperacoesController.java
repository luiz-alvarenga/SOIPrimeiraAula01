package controller;

public class OperacoesController {

    public OperacoesController() {
        super();
    }

    public void carregaVetor(int tamanho){
        int[] vet = new int[tamanho];

        for(int i = 0; i < vet[tamanho - 1]; i++) { // carrega o vetor com 0 em todas as posições
            vet[i] = 0;
        }

        double tempoIncial = System.nanoTime();

        for(int i = 0; i < vet[tamanho - 1]; i++) { //percorre o vetor, apenas acessando os valores contidos
            int a = vet[i];
        }

        double tempoFinal = System.nanoTime();
        double tempoTotal = tempoFinal - tempoIncial;

        tempoTotal = tempoTotal / Math.pow(10, 9);

        System.out.println("Tempo total do vetor[" + tamanho +"]: " + tempoTotal + "s.");
    }
}
