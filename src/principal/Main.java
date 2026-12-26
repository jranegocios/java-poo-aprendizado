package principal;
import model.Produto;

public class Main {
    public static void main(String[] args) {
        // instanciar objeto do tipo produto
       
        Produto p1 = new Produto("Notebook",3500,5);
       

        try {
            p1.setPreco(-100);
        } catch (Exception e) {
           System.out.println("Erro: "+e.getMessage());
        }
        try {
             p1.setQuantidade(-2);
        } catch (Exception e) {
           System.out.println("Erro: "+e.getMessage());
        }
       
        p1.mostrarDados();
       

    }
}
