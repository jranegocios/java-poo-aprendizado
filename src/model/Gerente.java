package model;

public class Gerente extends Funcionario{
    // atributo
    private String departamento;

    // contrutor
    public Gerente(String nome, double salario , String departamento){
        super(nome, salario);

        setDepartamento(departamento);
    }

    // metodo acessor
    public String getDepartamento(){
        return departamento;
    }

    // metodo modificador
    public void setDepartamento(String departamento){
        if(departamento == null || departamento.isBlank()){
            throw new IllegalArgumentException("Informe o departamento!");
        }
        this.departamento = departamento;
    }
    @Override
    public void mostrarDados(){
        super.mostrarDados();
        System.out.println("Departamento: "+ getDepartamento());
        System.out.println("=================================");
    }
}
