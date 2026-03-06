package br.com.fiap.bean;

public class FolhaDePagamento {
    public double salarioBruto;
    public int numeroDeDependentes;
    public double descontoINSS;
    public double valorPlanoDeSaude;

    public void calcularSalarioLiquido(){
        salarioBruto = 100000;
        numeroDeDependentes = 4;
        descontoINSS = 20;
        valorPlanoDeSaude = 500 * (numeroDeDependentes);

        double resultadoLiquido = salarioBruto - (valorPlanoDeSaude) * (descontoINSS/100);
    }
}
