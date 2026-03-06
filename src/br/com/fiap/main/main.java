package br.com.fiap.main;

import br.com.fiap.bean.FolhaDePagamento;

public class main {
    FolhaDePagamento folhaP = new FolhaDePagamento();

    folhaP.salarioBruto = 5000.00;
    folhaP.numeroDeDependentes = 3;
    double salarioLiquido = folhaP.calcularSalarioLiquido();

    system.out.printf("Salario Bruto: R$ %.2f %n", folhaP.salarioBruto);
    system.out.println("====================================");
    system.out.printf("Nº Dependentes: %d %n", folhaP.numeroDeDependentes);
    system.out.println("====================================");
    system.out.printf("Desconto INSS: R$ %.2f %n", folhaP.descontoINSS);
    system.out.println("====================================");
    system.out.printf("Plano de Saude: R$ %.2f %n", folhaP.valorPlanoDeSaude);
    system.out.println("====================================");
    system.out.printf("Salario Liquido: R$ %.2f %n", salarioLiquido);
}
