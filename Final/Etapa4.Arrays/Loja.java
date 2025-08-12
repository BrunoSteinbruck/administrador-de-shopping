public class Loja{
    private String nome;
    private int quantidadeFuncionarios;
    private double salarioBaseFuncionario;
    private Endereco endereco;
    private Data data;
    private Produto[] estoqueProdutos;
    
    public Loja(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data data,int quantidadeMaximaProdutos){
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = salarioBaseFuncionario;
        this.endereco = endereco;
        this.data = data;
        this.estoqueProdutos = new Produto[quantidadeMaximaProdutos];
    }
    public Loja(String nome, int quantidadeFuncionarios, Endereco endereco, Data data, int quantidadeMaximaProdutos){
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = -1;
        this.endereco = endereco;
        this.data = data;
        this.estoqueProdutos = new Produto[quantidadeMaximaProdutos];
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
        String resultado = "Loja parceira: " + nome + 
        ". Número de funcionários: " + quantidadeFuncionarios + 
        ". Salário base dos funcionários: " + salarioBaseFuncionario + 
        ". Endereço: " + endereco.toString() + 
        ". Data de fundação: " + data.toString() + 
        ". Produtos em estoque: ";
       
        boolean temProdutos = false;
        String produtos = "";
        for (Produto produto : estoqueProdutos) {
            if (produto != null) {
                produtos += produto.toString() + ", ";
                temProdutos = true;
            }
        }
        if (temProdutos) {
            produtos = produtos.substring(0, produtos.length() - 2);
            resultado += produtos;
        } else {
            resultado += "Nenhum produto em estoque";
        }
    return resultado;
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
    public Produto[] getEstoqueProdutos() {
        return estoqueProdutos;
    }
    public void imprimeProdutos() {
        boolean temProdutos = false;
        for (Produto produto : estoqueProdutos) {
            if (produto != null) {
                System.out.println(produto.toString());
                temProdutos = true;
            }
        }
        if (!temProdutos) {
            System.out.println("Nenhum produto em estoque");
        }
    }
    public boolean insereProduto(Produto produto) {
        for (int i = 0; i < estoqueProdutos.length; i++) {
            if (estoqueProdutos[i] == null) {
                estoqueProdutos[i] = produto;
                return true;
            }
        }
        return false;
    }
    public boolean removeProduto(String nomeProduto) {
        for (int i = 0; i < estoqueProdutos.length; i++) {
            if (estoqueProdutos[i] != null && estoqueProdutos[i].getNome().equals(nomeProduto)) {
                estoqueProdutos[i] = null;
                return true;
            }
        }
        return false;
    }
}