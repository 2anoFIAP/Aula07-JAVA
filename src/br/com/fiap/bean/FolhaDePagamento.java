package br.com.fiap.bean;

public class FolhaDePagamento {
    public double salarioBruto;
    public int numeroDeDependentes;
    public double descontoINSS;
    public double valorPlanoDeSaude;

    public void calcularSalarioLiquido(){
        descontoINSS = salarioBruto * 0.10;

        valorPlanoDeSaude = numeroDeDependentes * 100;

        double salarioLiquido = salarioBRuto - descontoINSS - valorPlanoDeSaude;
        return salarioLiquido;
    }
}
