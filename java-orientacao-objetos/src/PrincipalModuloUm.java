// CURSO Java: aplicando a Orientação a Objetos
// Módulo 1 Modelando o ScreenMatch

public class PrincipalModuloUm {
    public static void main(String[] args) {
        FilmeModuloUm meuFilmeModuloUm = new FilmeModuloUm();
        meuFilmeModuloUm.nome = "Harry Potter: E a Pedra Filosofal";
        meuFilmeModuloUm.anoDeLancamento = 2001;
        meuFilmeModuloUm.duracaoEmMinutos = 153;

/* Antes de aprendermos sobre orientação a objetos, usavamos o sout para exibir na tela o que estava sendo referenciado, 
mas agora podemos chamar o metodo que foi definido lá na classe. Abaixo está o modo como era feito.
        System.out.println(meuFilmePreferidoModuloUm.nome);
        System.out.println(meuFilmePreferidoModuloUm.anoDeLancamento);
*/

        meuFilmeModuloUm.exibeFichaTecnicaModuloUm();
        meuFilmeModuloUm.avaliaFilme(9.5);
        meuFilmeModuloUm.avaliaFilme(8);
        meuFilmeModuloUm.avaliaFilme(10);
        System.out.println(meuFilmeModuloUm.somaDasAvaliacoesDoFilme);
        System.out.println(meuFilmeModuloUm.totalDeAvaliacoes);
        System.out.println(meuFilmeModuloUm.pegaMediaDasAvaliacoes());



// Desafio proposto no módulo 1

// Atividade prática 1.:
        Pessoa pessoa1 = new Pessoa();
        pessoa1.exibeFrase();


// Atividade prática 2.:
        Calculadora calculadora = new Calculadora();
        double resultado = calculadora.calculeDobro(4.5);
        System.out.println(resultado);


// Atividade prática 3.:
        Musica minhaMusica = new Musica();
//      minhaMusica.setTituloMusical("Whats Makes You Beautiful");   // (neste mosdulo do curso ainda não aprendemos sobre o set ou private). Quando se cria um metodo de limite de tamanho ai não usmaos mais o atributo criado e sim o nome do atributo com o set na frente, por isso o atributo se torna privado e não mais público.
        minhaMusica.tituloMusical = "Whats Makes You Beautiful";
        minhaMusica.artista = "On Direction";
        minhaMusica.anoLancamento = 2011;

        
        minhaMusica.avaliaMusica(7);
        minhaMusica.avaliaMusica(8.5);
        
        minhaMusica.exibeFichaTecnica();
        System.out.println("Soma das avaliações: " + minhaMusica.somaAvaliacoesMusica);
        System.out.println("Número de avaliações: " + minhaMusica.numAvaliacao);
        System.out.println("Média das avaliações " + minhaMusica.calculaMediaAvaliacoes());



// Atividade prática 4.:
        Carro carro = new Carro();
        carro.modelo = "Corsa";
        carro.ano = 2009;
        carro.cor = "Branco";

        carro.exibeFichaTecnica();
        System.out.println("O carro tem: " + carro.calculoIdadeCarro() + " anos");


// Atividade prática 5.:
        Aluno aluno = new Aluno();
        aluno.nome = "Megui Sb";
        aluno.idade = 12;

        aluno.exibeInformacoesAluno();


    }
}
