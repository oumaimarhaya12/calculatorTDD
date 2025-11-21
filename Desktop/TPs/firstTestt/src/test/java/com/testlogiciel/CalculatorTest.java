package com.testlogiciel;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.text.MessageFormat;
import java.time.Duration;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CalculatorTest {

    private Calculator calculator;
    private static Instant startedAt;

    @BeforeAll
    static void initStartingTime() {
        System.out.println("========================================");
        System.out.println("Début des tests de la calculatrice");
        System.out.println("========================================");
        startedAt = Instant.now();
    }

    @BeforeEach
    void init() {
        calculator = new Calculator();
        System.out.println("Méthode exécutée avant chaque test");
    }

    @AfterEach
    void undefCalculator() {
        System.out.println("Appel après chaque test");
        calculator = null;
    }

    @AfterAll
    static void showTestDuration() {
        Instant endedAt = Instant.now();
        long duration = Duration.between(startedAt, endedAt).toMillis();
        System.out.println("========================================");
        System.out.println(MessageFormat.format("Durée des tests : {0} ms", duration));
        System.out.println("========================================");
    }

    // ==================== TESTS D'ADDITION ====================

    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource({
            "1, 3, 4",
            "100, 90, 190",
            "1000, 2000, 3000",
            "-5, -3, -8",
            "0, 0, 0",
            "5, 3, 8",
            "-5, -3, -8",
            "5, -3, 2",
            "10, 0, 10",
            "-10, 0, -10"
    })
    void addShouldReturnExpectedResult(int a, int b, int expected) {
        assertThat(calculator.add(a, b)).isEqualTo(expected);
    }

    // ==================== TESTS DE SOUSTRACTION ====================

    @ParameterizedTest(name = "{0} - {1} = {2}")
    @CsvSource({
            "10, 5, 5",
            "100, 50, 50",
            "5, 10, -5",
            "0, 0, 0",
            "-5, -3, -2"
    })
    void subtractShouldReturnExpectedResult(int a, int b, int expected) {
        assertThat(calculator.subtract(a, b)).isEqualTo(expected);
    }

    // ==================== TESTS DE MULTIPLICATION ====================

    @ParameterizedTest(name = "{0} × {1} = {2}")
    @CsvSource({
            "2, 3, 6",
            "10, 10, 100",
            "-5, 3, -15",
            "0, 100, 0",
            "-4, -5, 20"
    })
    void multiplyShouldReturnExpectedResult(int a, int b, int expected) {
        assertThat(calculator.multiply(a, b)).isEqualTo(expected);
    }

    // ==================== TESTS DE DIVISION ====================

    @ParameterizedTest(name = "{0} ÷ {1} = {2}")
    @CsvSource({
            "10, 2, 5.0",
            "20, 4, 5.0",
            "100, 10, 10.0",
            "9, 3, 3.0",
            "-15, 3, -5.0"
    })
    void divideShouldReturnExpectedResult(int a, int b, double expected) {
        assertThat(calculator.divide(a, b)).isEqualTo(expected);
    }

    @Test
    void divideByZeroShouldThrowException() {
        assertThatThrownBy(() -> calculator.divide(10, 0))
                .isInstanceOf(ArithmeticException.class)
                .hasMessageContaining("Division par zéro");
    }

    // ==================== NOUVEAUX TESTS (POWER, ISEVEN, ABSOLUTE VALUE, MODULO) ====================

    // ---------- POWER ----------
    @ParameterizedTest(name = "{0}^{1} = {2}")
    @CsvSource({
            "2, 3, 8",
            "5, 0, 1",
            "0, 5, 0",
            "1, 10, 1",
            "3, 2, 9"
    })
    void powerShouldReturnExpectedResult(int base, int exponent, int expected) {
        assertThat(calculator.power(base, exponent)).isEqualTo(expected);
    }

    // ---------- IS EVEN ----------
    @ParameterizedTest(name = "isEven({0}) = {1}")
    @CsvSource({
            "4, true",
            "7, false",
            "0, true",
            "-2, true",
            "-5, false"
    })
    void isEvenShouldReturnExpected(int number, boolean expected) {
        assertThat(calculator.isEven(number)).isEqualTo(expected);
    }

    // ---------- ABSOLUTE VALUE ----------
    @ParameterizedTest(name = "absoluteValue({0}) = {1}")
    @CsvSource({
            "5, 5",
            "-3, 3",
            "0, 0",
            "-100, 100",
            "42, 42"
    })
    void absoluteValueShouldReturnExpected(int number, int expected) {
        assertThat(calculator.absoluteValue(number)).isEqualTo(expected);
    }

    // ---------- MODULO ----------
    @ParameterizedTest(name = "{0} % {1} = {2}")
    @CsvSource({
            "10, 3, 1",
            "15, 5, 0",
            "-7, 3, -1",
            "20, 7, 6",
            "-10, 4, -2"
    })
    void moduloShouldReturnExpected(int a, int b, int expected) {
        assertThat(calculator.modulo(a, b)).isEqualTo(expected);
    }

    @Test
    void moduloByZeroShouldThrowException() {
        assertThatThrownBy(() -> calculator.modulo(5, 0))
                .isInstanceOf(ArithmeticException.class)
                .hasMessageContaining("Division par zéro");
    }
}
