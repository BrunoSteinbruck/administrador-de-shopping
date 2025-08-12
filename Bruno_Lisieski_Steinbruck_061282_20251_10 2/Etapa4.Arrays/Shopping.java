public class Shopping {
    private String nome;
    private Endereco endereco;
    private Loja[] lojas;

    public Shopping(String nome, Endereco endereco, int quantidadeMaximaLojas) {
        this.nome = nome;
        this.endereco = endereco;
        this.lojas = new Loja[quantidadeMaximaLojas];
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Endereco getEndereco() {
        return endereco;
    }
    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
    public Loja[] getLojas() {
        return lojas;
    }
    public void setLojas(Loja[] lojas) {
        this.lojas = lojas;
    }
    public String toString() {
        String resultado = "Shopping: " + nome + 
                           ". Endereço: " + endereco.toString() + 
                           ". Lojas: ";

        boolean temLojas = false;
        String lojasShopping = "";
        for (Loja loja : lojas) {
            if (loja != null) {
                lojasShopping += loja.toString() + ", ";
                temLojas = true;
            }
        }
        if (temLojas) {
            lojasShopping = lojasShopping.substring(0, lojasShopping.length() - 2);
            resultado += lojasShopping;
        } else {
            resultado += "Nenhuma loja cadastrada";
        }
        return resultado;
    }
    public boolean insereLoja(Loja loja){
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] == null) {
                lojas[i] = loja;
                return true;
            }
        }
        return false;
    }
    public boolean removeLoja(String nomeLoja) {
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] != null && lojas[i].getNome().equals(nomeLoja)) {
                lojas[i] = null;
                return true;
            }
        }
        return false;
    }
    public int quantidadeLojasPorTipo(String tipoLoja) {
        if (!tipoLoja.equalsIgnoreCase("Cosmetico") && 
            !tipoLoja.equalsIgnoreCase("Vestuario") && 
            !tipoLoja.equalsIgnoreCase("Bijuteria") && 
            !tipoLoja.equalsIgnoreCase("Alimentacao") && 
            !tipoLoja.equalsIgnoreCase("Informática")) {
            return -1;
        }
        int quantidade = 0;
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] != null) {
                if (tipoLoja.equalsIgnoreCase("Cosmetico") && lojas[i] instanceof Cosmetico) {
                    quantidade++;
                } else if (tipoLoja.equalsIgnoreCase("Vestuario") && lojas[i] instanceof Vestuario) {
                    quantidade++;
                } else if (tipoLoja.equalsIgnoreCase("Bijuteria") && lojas[i] instanceof Bijuteria) {
                    quantidade++;
                } else if (tipoLoja.equalsIgnoreCase("Alimentacao") && lojas[i] instanceof Alimentacao) {
                    quantidade++;
                } else if (tipoLoja.equalsIgnoreCase("Informática") && lojas[i] instanceof Informatica) {
                    quantidade++;
                }
            }
        }
        return quantidade;
    }
    public Informatica lojaSeguroMaisCaro() {
        Informatica lojaMaiorSeguro = null;
        double maiorSeguro = -1;
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] != null && lojas[i] instanceof Informatica) {
                Informatica lojaInformatica = (Informatica) lojas[i];
                double seguroAtual = lojaInformatica.getSeguroEletronicos();
                if (seguroAtual > maiorSeguro) {
                    maiorSeguro = seguroAtual;
                    lojaMaiorSeguro = lojaInformatica;
                }
            }
        }
        return lojaMaiorSeguro;
    }
}