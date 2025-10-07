package triangulo;

public class Triangulo {

    private double valorA;
    private double valorB;
    private double valorC;

    /**
     * Construtor sem argumento.
     */
    public Triangulo() {
        this(0.0, 0.0, 0.0);
    }

    /**
     * Construtor com argumento.
     *
     * @param valorA Um valor real.
     * @param valorB Um valor real.
     * @param valorC Um valor real.
     */
    public Triangulo(double valorA, double valorB, double valorC) {
        setValorA(valorA);
        setValorB(valorB);
        setValorC(valorC);
    }

    public double getValorA() {
        return valorA;
    }

    public double getValorB() {
        return valorB;
    }

    public double getValorC() {
        return valorC;
    }

    public void setValorA(double valorA) {
        this.valorA = valorA;
    }

    public void setValorB(double valorB) {
        this.valorB = valorB;
    }

    public void setValorC(double valorC) {
        this.valorC = valorC;
    }

    /**
     * Verifica se os lados formam um triângulo.
     *
     * @return true se for triângulo, false caso contrário
     */
    public boolean eTriangulo() {
        // Todos os lados devem ser positivos
        if (valorA <= 0 || valorB <= 0 || valorC <= 0) {
            return false;
        }
        // A soma de dois lados deve ser maior que o terceiro
        if ((valorA + valorB) <= valorC || 
            (valorA + valorC) <= valorB || 
            (valorB + valorC) <= valorA) {
            return false;
        }
        return true;
    }

    /**
     * Retorna o tipo do triângulo.
     *
     * @return String com o tipo do triângulo
     */
    public String getTipo() {
        if (!eTriangulo()) {
            return "Não é triângulo";
        }

        if (valorA == valorB && valorB == valorC) {
            return "Equilátero";
        } else if (valorA == valorB || valorB == valorC || valorA == valorC) {
            return "Isósceles";
        } else {
            return "Escaleno";
        }
    }
}
