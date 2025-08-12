public class Data{
    private int dia;
    private int mes;
    private int ano;
    
    public Data(int dia, int mes, int ano){
        if (dataValida(dia, mes, ano)){
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        } 
        else {
            System.out.println("Data inválida. 01/01/2000.");
            this.dia = 1;
            this.mes = 1;
            this.ano = 2000;
        }
    }
    private boolean dataValida(int dia, int mes, int ano) {
        if (mes < 1 || mes > 12 || dia < 1) {
            return false;
        }
        int[] diasNoMes = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
    if (mes == 2 && anoBissexto(ano)) {
            return dia <= 29;
        }
        return dia <= diasNoMes[mes - 1];
    }
    private boolean anoBissexto(int ano) {
        return (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);
    }
    public String toString() {
        return dia + "/" + mes + "/" + ano;
    }
    public boolean verificaAnoBissexto(){
        if (ano % 4 == 0 && ano % 100 != 0 || ano % 400 == 0)
        return true;
        else
        return false;
    }
    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        if (dataValida(dia, this.mes, this.ano)) {
            this.dia = dia;
        } else {
            System.out.println("Dia inválido. Mantendo valor atual.");
        }
    }

    public int getMes() {
        return mes;
    }
    
    public void setMes(int mes) {
        if (dataValida(this.dia, mes, this.ano)) {
            this.mes = mes;
        } else {
            System.out.println("Mês inválido. Mantendo valor atual.");
        }
    }

    public int getAno() {
        return ano;
    }
    
    public void setAno(int ano) {
        if (dataValida(this.dia, this.mes, ano)) {
            this.ano = ano;
        } else {
            System.out.println("Ano inválido. Mantendo valor atual.");
        }
    }
}