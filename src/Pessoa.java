import java.util.Date;


public class Pessoa {
    private int matricula;
    private String nome;    
    private Date dataNascimento;
    private String cpf;
    private String endereco;
    private String cidade;

    public void setNome (String nome){
        this.nome = nome;
    }

    public String getNome (){
        return this.nome;
    }


    public void falar (){
        System.out.println("Estou falando");
        
    }
}
