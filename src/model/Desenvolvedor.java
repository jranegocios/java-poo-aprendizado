package model;

public class Desenvolvedor extends Funcionario {
    // atributos
    private String linguagem;

    // contrutor
    public Desenvolvedor(String nome, double salario, String linguagem){
        // super chama o construtor pai Funcionario
        super(nome, salario);

        this.linguagem = linguagem;
    }

    // metodo acessor
    public String getLinguagem(){
        return linguagem;
    }

    // sobrescrita usando @Override
    @Override
    public void mostrarDados(){
        super.mostrarDados();
        System.out.println("Linguagem: " + getLinguagem());
        System.out.println("=================================");
    }

}
