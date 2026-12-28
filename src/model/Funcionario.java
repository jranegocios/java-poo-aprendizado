package model;

public class Funcionario {
    // atributos
    private String nome;
    // private String cargo;
    private double salario;

    // contrutor
    public Funcionario(String nome, double salario){
        this.nome = nome;
        // this.cargo = cargo;
        this.salario = salario;
    }

    // metodos acessores 
    public String getNome(){
        return nome;
    }
    // public String getCargo(){
    //     return cargo;
    // }
    public double getSalario(){
        return salario;
    }
    // metodo mostrarDados
    public void mostrarDados(){
        System.out.println("Nome: "+ getNome());
        // System.out.println("Cargo: "+ getCargo());
        System.out.println("Salario: "+ getSalario());
        System.out.println("========================");
    }
}
