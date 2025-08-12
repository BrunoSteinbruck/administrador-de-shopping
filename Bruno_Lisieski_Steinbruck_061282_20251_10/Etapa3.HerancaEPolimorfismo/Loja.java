public class Loja{
    private String nome;
    private int quantidadeFuncionarios;
    private double salarioBaseFuncionario;
    private Endereco endereco;
    private Data data;
    
    public Loja(String nome, int quantidadeFuncionarios, double salarioBaseFuncionarios, Endereco endereco, Data data){
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = salarioBaseFuncionario;
        this.endereco = endereco;
        this.data = data;
    }
    public Loja(String nome, int quantidadeFuncionarios, Endereco endereco, Data data){
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = -1;
        this.endereco = endereco;
        this.data = data;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public String getNome(){
        return nome;
    }
    public void setQuantidadeFuncionarios(int quantidadeFuncionarios){
        this.quantidadeFuncionarios = quantidadeFuncionarios;
    }
    public int getQuantidadeFuncionarios(){
        return quantidadeFuncionarios;
    }
    public void setSalarioBaseFuncionario(double salarioBaseFuncionario){
        this.salarioBaseFuncionario = salarioBaseFuncionario;
    }
    public double getSalarioBaseFuncionario(){
        return salarioBaseFuncionario;
    }
    public String toString() {
    return "Loja parceira: " + nome + 
        ". Número de funcionários: " + quantidadeFuncionarios + 
        ". Salário base dos funcionários: " + salarioBaseFuncionario + 
        ". Endereço: " + endereco.toString() + 
        ". Data de fundação: " + data.toString() + ".";
    }
    public double gastosComSalario(){
        if (salarioBaseFuncionario == -1)
            return -1;
        else
            return (quantidadeFuncionarios*salarioBaseFuncionario);
    }
    public char tamanhoDaLoja(){
        if (quantidadeFuncionarios <10)
            return 'P';
        else if (quantidadeFuncionarios>=10 && quantidadeFuncionarios<=30)
            return 'M';
        else
            return 'G';
    }
    public Endereco getEndereco() {
        return endereco;
    }
    
    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
    
    public Data getDataFundacao() {
        return data;
    }
    
    public void setDataFundacao(Data data) {
        this.data = data;
    }

}