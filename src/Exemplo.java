

public class Exemplo {

    public Double calcularSalarioLiquido(Double salarioBruto, Integer diasTrabalhados) {

        Double inss = calcularInss(salarioBruto);
        Double vt = calcularValeTransporte(salarioBruto);
        Double ir = calcularImpostoRenda(salarioBruto);
        Double valeAlimentacao = calcularValeAlimentacao(diasTrabalhados);

        // salário líquido
        return salarioBruto - inss - vt - ir + valeAlimentacao;
    }

    // ---------------- MÉTODOS PRIVADOS ---------------- //

    private Double calcularInss(Double salarioBruto) {
        // Exemplo: 8% do salário
        return salarioBruto * 0.08;
    }

    private Double calcularValeTransporte(Double salarioBruto) {
        // Exemplo: 6% do salário
        return salarioBruto * 0.06;
    }

    private Double calcularImpostoRenda(Double salarioBruto) {
        if (salarioBruto <= 2112.00) {
            return 0.0;
        } else if (salarioBruto <= 2826.65) {
            return salarioBruto * 0.075;
        } else if (salarioBruto <= 3751.05) {
            return salarioBruto * 0.15;
        } else if (salarioBruto <= 4664.68) {
            return salarioBruto * 0.225;
        } else {
            return salarioBruto * 0.275;
        }
    }

    private Double calcularValeAlimentacao(Integer diasTrabalhados) {
        // Exemplo: R$ 20 por dia
        return diasTrabalhados * 20.0;
    }
}

/*
public class PagamentoService {

	public Double calcularSalarioLiquido(Double salarioBruto, Integer diasTrabalhados) {

		// Calculo INSS (exemplo: 8%)
		Double inss = salarioBruto * 0.08;

		// Calculo VT (6% do salario bruto)
		Double vt = salarioBruto * 0.06;

		// Calculo IR (tabela exemplo)
		Double ir = 0.0;

		if (salarioBruto <= 2112.00) {
			ir = 0.0;
		} else if (salarioBruto <= 2826.65) {
			ir = salarioBruto * 0.075;
		} else if (salarioBruto <= 3751.05) {
			ir = salarioBruto * 0.15;
		} else if (salarioBruto <= 4664.68) {
			ir = salarioBruto * 0.225;
		} else {
			ir = salarioBruto * 0.275;
		}

		// Vale alimentação: R$ 20 por dia
		Double valeAlimentacao = diasTrabalhados * 20.0;

		// Salário líquido
		Double salarioLiquido = salarioBruto - inss - vt - ir + valeAlimentacao;

		return salarioLiquido;
	}
}
*/
