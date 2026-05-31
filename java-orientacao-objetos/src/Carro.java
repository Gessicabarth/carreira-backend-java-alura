// Desafio proposto no módulo 1

// Atividade prática 4.:
public class Carro {
    String modelo;
    int ano;
    String cor;
    int anoAtual = 2026;

    public void exibeFichaTecnica(){
        System.out.println("Modelo do carro: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Cor: " + cor);
    }

    public int calculoIdadeCarro(){
        return anoAtual - ano;
    }
}
