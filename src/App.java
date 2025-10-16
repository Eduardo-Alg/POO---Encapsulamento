public class App {
    public static void main(String[] args) throws Exception {
        
        
        Pessoa pessoa = new Pessoa ();
        pessoa.setNome("Eduardo");
        System.out.println("Nome..: " + pessoa.getNome());
        
        Funcionario f = new Funcionario ();
        double salario = 5000;
        f.salario(salario);
        f.setNome("Eduardo");
        f.setIdade(28);

        System.out.println("Nome..: " + f.getNome());
        System.out.println(("Idade..: " + f.getIdade()));
    }
}


