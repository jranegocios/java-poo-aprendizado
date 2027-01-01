package model;

public class Desenvolvedor extends Funcionario {
    // atributos
    private String linguagem;

    // contrutor
    public Desenvolvedor(String nome, double salario, String linguagem){
        // super chama o construtor pai Funcionario
        super(nome, salario);


       setLinguagem(linguagem);
    }

    // metodo acessor
    public String getLinguagem(){
        return linguagem;
    }

    // metodo modificador 
    public void setLinguagem(String linguagem){
        if(linguagem == null || linguagem.isBlank()){
            throw new IllegalArgumentException("Informe uma linguagem");
        }

        this.linguagem = linguagem;
    }

    // sobrescrita usando @Override
    @Override
    public void mostrarDados(){
        super.mostrarDados();
        System.out.println("Linguagem: " + getLinguagem());
        System.out.println("=================================");
    }

}
