public class Produto{
    private String nome;
    private double preco;
    private Data dataValidade;
    
    public Produto(String nome, double preco, Data dataValidade){
        this.nome = nome;
        this.preco = preco;
        this.dataValidade = dataValidade;
    }
    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome=nome;
    }
    public double getPreco(){
        return preco;
    }
    public void setPreco(double preco){
        this.preco=preco;
    }
    public Data getDataValidade() {
    return dataValidade;
    }
    public void setDataValidade(Data dataValidade) {
        this.dataValidade = dataValidade;
    }
    public String toString() {
    return "Produto: " + nome + 
        " . Preço: " + preco + 
        " . Validade: " + dataValidade.toString() + ".";
    }
    public boolean estaVencido(Data dataAtual) {
    if (dataValidade.getAno() < dataAtual.getAno()) {
        return true;
    } else if (dataValidade.getAno() == dataAtual.getAno()) {
        if (dataValidade.getMes() < dataAtual.getMes()) {
            return true;
        } else if (dataValidade.getMes() == dataAtual.getMes()) {
            if (dataValidade.getDia() < dataAtual.getDia()) {
                return true;
            }
        }
    }
    return false;
    }
}