package model;

public class Funcionario {
    // atributos
    private String nome;
    // private String cargo;
    private double salario;

    // contrutor
    public Funcionario(String nome, double salario){
        setNome(nome);
        setSalario(salario);
    }

    // metodos acessores 
    public String getNome(){
        return nome;
    }
    
    public double getSalario(){
        return salario;
    }

    public void setNome(String nome){
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Informe o nome do funcionario");
        }
        this.nome = nome;
    }

    public void setSalario(double salario){
        if(salario <= 0 ){
            throw new IllegalArgumentException("Salario nao pode ser menor ou igual a zero");
        }
       this.salario = salario;
    }
    // metodo mostrarDados
    public void mostrarDados(){
        System.out.println("Nome: "+ getNome());
        // System.out.println("Cargo: "+ getCargo());
        System.out.println("Salario: "+ getSalario());
    }
}
