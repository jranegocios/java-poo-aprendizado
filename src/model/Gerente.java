package model;

public class Gerente extends Funcionario{
    // atributo
    private String departamento;

    // contrutor
    public Gerente(String nome, double salario , String departamento){
        super(nome, salario);

        this.departamento = departamento;
    }

    // metodo acessor
    public String getDepartamento(){
        return departamento;
    }

    @Override
    public void mostrarDados(){
        super.mostrarDados();
        System.out.println("Departamento: "+ getDepartamento());
        System.out.println("=================================");
    }
}
