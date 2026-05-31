// CURSO Java: aplicando a Orientação a Objetos
// Módulo 2 - Controlando o acesso e a escrita nos dados da aplicação

public class Principal {
    public static void main(String[] args) {
        Filme meuPreferidoFilme = new Filme();
        meuPreferidoFilme.nome = "Harry Potter e o Cálice de Fogo";
        meuPreferidoFilme.anoDeLancamento = 2005;
        meuPreferidoFilme.duracaoEmMinutos = 157;


        meuPreferidoFilme.exibeFichaTecnica();
        meuPreferidoFilme.avaliaFilme(9.5);
        meuPreferidoFilme.avaliaFilme(8);
        meuPreferidoFilme.avaliaFilme(10);
        System.out.println(meuPreferidoFilme.somaDasAvaliacoesDoFilme);
        System.out.println(meuPreferidoFilme.totalDeAvaliacoes);
        System.out.println(meuPreferidoFilme.pegaMediaDasAvaliacoes());
    }
}