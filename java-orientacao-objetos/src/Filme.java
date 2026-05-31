// CURSO Java: aplicando a Orientação a Objetos
// Módulo 2 - Controlando o acesso e a escrita nos dados da aplicação

public class Filme {
    String nome;
    int anoDeLancamento;
//    boolean incluidoNoPlano;
    double somaDasAvaliacoesDoFilme;
    int totalDeAvaliacoes;
    int duracaoEmMinutos;

    public void exibeFichaTecnica() {
        System.out.println("Nome do filme: " + nome);
        System.out.println("Ano de lançamento: " + anoDeLancamento);
    }

    void avaliaFilme(double notaFilme) {
        somaDasAvaliacoesDoFilme += notaFilme;
        totalDeAvaliacoes++;
    }

    double pegaMediaDasAvaliacoes () {
        return  somaDasAvaliacoesDoFilme / totalDeAvaliacoes;
    }

}
