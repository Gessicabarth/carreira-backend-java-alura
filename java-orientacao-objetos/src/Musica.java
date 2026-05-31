// Desafio proposto no módulo 1

// Atividade prática 3.:
public class Musica {
    String tituloMusical;
//  private String tituloMusical;   //quando se tem um metodo com limite de tamanho ai colocamos o atributo criado como privado para que outras pessoas não consigam acessar/vizualizar.
    String artista;
    int anoLancamento;
    double somaAvaliacoesMusica;
    int numAvaliacao;

    public void exibeFichaTecnica(){
        System.out.println("Nome da música: " + tituloMusical);
        System.out.println("Ano de lançamento: " + anoLancamento);
        System.out.println("Artista: " + artista);
    }

    public void avaliaMusica(double notaPelaMusica){
        somaAvaliacoesMusica += notaPelaMusica;
        numAvaliacao++;
    }

    public double calculaMediaAvaliacoes(){
        return somaAvaliacoesMusica / numAvaliacao;
    }

// Opção de metodo com expecificação do tamanho máximo de caracteres do título.
//    public void setTituloMusical(String titulo){
//        if(titulo.length() <= 255){
//            tituloMusical = titulo;
//        } else {
//            System.out.println("Limite maximo excedido");
//        }
//    }

}

