// CURSO Java: aplicando a Orientação a Objetos
// Módulo 1 Modelando o ScreenMatch

public class FilmeModuloUm {
    String nome;
    int anoDeLancamento;
//    boolean incluidoNoPlano;
    double somaDasAvaliacoesDoFilme;
    int totalDeAvaliacoes;
    int duracaoEmMinutos;

    void exibeFichaTecnicaModuloUm() {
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
