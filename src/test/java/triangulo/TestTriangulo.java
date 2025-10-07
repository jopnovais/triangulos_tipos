package triangulo;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TestTriangulo {

    /**
     * Ele verifica vários casos para o método eTriangulo().
     * A ordem das colunas no CsvSource é: ladoA, ladoB, ladoC, resultadoEsperado.
     */
    @ParameterizedTest(name = "Lados [{0}, {1}, {2}], esperado: {3}")
    @CsvSource({
        "2.0, 2.0, 3.0, true",     // Triângulo isósceles válido
        "3.0, 4.0, 5.0, true",     // Triângulo escaleno válido
        "5.0, 5.0, 5.0, true",     // Triângulo equilátero válido
        "2.0, 3.0, 6.0, false",    // Inválido (2+3 não é > 6)
        "-1.0, 2.0, 3.0, false",   // Inválido (lado negativo)
        "1.0, 2.0, 3.0, false",    // Inválido (1+2 não é > 3, é igual)
        "0.0, 4.0, 5.0, false"     // Inválido (lado zero)
    })
    void testCondicaoDeExistencia(double a, double b, double c, boolean esperado) {
        Triangulo tri = new Triangulo(a, b, c);
        boolean retornoFeito = tri.eTriangulo();
        assertEquals(esperado, retornoFeito);
    }

    /**
     * A ordem das colunas no CsvSource é: ladoA, ladoB, ladoC, tipoEsperado.
     */
    @ParameterizedTest(name = "Lados [{0}, {1}, {2}], tipo: {3}")
    @CsvSource({
        "2.0, 2.0, 2.0, Equilátero",
        "2.0, 2.0, 3.0, Isósceles",
        "3.0, 4.0, 5.0, Escaleno",
        "2.0, 3.0, 6.0, Não é triângulo"
    })
    void testTiposDeTriangulo(double a, double b, double c, String tipoEsperado) {
        Triangulo tri = new Triangulo(a, b, c);
        String retornoFeito = tri.getTipo();
        assertEquals(tipoEsperado, retornoFeito);
    }
}