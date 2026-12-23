package model;

public class Produto{
    // atributos
    public String nome;
    public double preco;
    public int quantidade;

    public void mostrarDados(){
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade: " + quantidade);
    }
}