package model;

public class Produto{
    // atributos
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // metodos acessore
    public String getNome(){
        return nome;
    }
    public double getPreco(){
        return preco;
    }

    public int getQuantidade(){
        return quantidade;
    }

    public  void setNome(String nome){
        this.nome = nome;
    }
    public void setPreco(double preco){
        if(preco <=0){
            throw new IllegalArgumentException("O preco deve ser maior que zero.");
        }
        this.preco = preco;
    }
    public void setQuantidade(int quantidade){
        this.quantidade = quantidade;
    }
    public void mostrarDados(){
        System.out.println("Nome: " + getNome());
        System.out.println("Preço: " + getPreco());
        System.out.println("Quantidade: " + getQuantidade());
        System.out.println("==========================");
    }
}