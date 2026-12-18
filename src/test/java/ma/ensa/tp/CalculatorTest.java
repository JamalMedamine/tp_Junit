package ma.ensa.tp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    @Test
    void additionDeuxEntiers() {
        Calculator calculator = new Calculator();

        int resultat = calculator.add(5, 3);

        assertEquals(8, resultat);
    }

    @Test
    void soustractionDeuxEntiers() {
        Calculator calculator = new Calculator();

        int resultat = calculator.subtract(3, 5);

        assertEquals(-2, resultat);
    }

    @Test
    void multiplicationDeuxEntiers() {
        Calculator calculator = new Calculator();

        int resultat = calculator.multiply(6, 4);

        assertEquals(24, resultat);
    }

    @Test
    void multiplicationParZero() {
        Calculator calculator = new Calculator();

        assertEquals(0, calculator.multiply(8, 0));
    }

    @Test
    void divisionDeuxEntiers() {
        Calculator calculator = new Calculator();

        double resultat = calculator.divide(7, 2);

        assertEquals(3.5, resultat, 0.0001);
    }

    @Test
    void divisionDeZero() {
        Calculator calculator = new Calculator();

        assertEquals(0, calculator.divide(0, 5), 0.0001);
    }

    @Test
    void divisionParZeroDeclencheUneException() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    @Test
    void calculerTotal() {
        Calculator calculator = new Calculator();

        double resultat = calculator.calculateTotal(120, 3);

        assertEquals(360, resultat, 0.0001);
    }

    @Test
    void calculerTotalAvecPrixZero() {
        Calculator calculator = new Calculator();

        assertEquals(0, calculator.calculateTotal(0, 2), 0.0001);
    }

    @Test
    void calculerTotalAvecPrixNegatifDeclencheUneException() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.calculateTotal(-10, 2));
    }

    @Test
    void calculerTotalAvecQuantiteZeroDeclencheUneException() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.calculateTotal(10, 0));
    }

    @Test
    void appliquerRemise() {
        Calculator calculator = new Calculator();

        double resultat = calculator.applyDiscount(500, 10);

        assertEquals(450, resultat, 0.0001);
    }

    @Test
    void appliquerRemiseDeZeroPourcent() {
        Calculator calculator = new Calculator();

        assertEquals(500, calculator.applyDiscount(500, 0), 0.0001);
    }

    @Test
    void appliquerRemiseDeCentPourcent() {
        Calculator calculator = new Calculator();

        assertEquals(0, calculator.applyDiscount(500, 100), 0.0001);
    }

    @Test
    void appliquerRemiseAvecMontantNegatifDeclencheUneException() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(-100, 10));
    }

    @Test
    void appliquerRemiseAvecTauxNegatifDeclencheUneException() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(100, -1));
    }

    @Test
    void appliquerRemiseAvecTauxSuperieurACentDeclencheUneException() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(100, 101));
    }
}
