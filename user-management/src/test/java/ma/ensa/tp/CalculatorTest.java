package ma.ensa.tp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
    Calculator calculator = new Calculator();

    @Test
    void additionDeuxEntiers() {

        int resultat = calculator.add(5, 3);

        assertEquals(8, resultat);
    }
    @Test
    void soustractionDeuxEntiers(){
        assertEquals(-2, calculator.subtract(5,7));
    }
    @Test
    void multiplicationDeuxEntiers(){
        assertEquals(24,calculator.multiply(6,4));
    }
    @Test
    void divisionDeuxEntiers(){
        assertEquals(3.5,calculator.divide(7,2));
    }
    @Test
    void calculateTotalTest(){
        assertEquals(360, calculator.calculateTotal(120,3));
    }
    @Test
    void applyDiscountTest(){
        assertEquals(450, calculator.applyDiscount(500, 10));
    }
    @Test
    void multiplication_avec_zero_Test(){
        assertEquals(0, calculator.multiply(0, 8));
    }
    @Test
    void devision_avec_zero_Test(){
        assertEquals(0, calculator.divide(0, 5));
    }
    @Test
    void devision_sur_zero_Test(){
        assertThrows(IllegalArgumentException.class, ()-> calculator.divide(5, 0));
    }
    @Test
    void calculer_total_zero_Test(){
        assertEquals(0, calculator.calculateTotal(0, 2));
    }
    @Test
    void calculer_total_negatif_Test(){
        assertThrows(IllegalArgumentException.class, ()-> calculator.calculateTotal(-10, 2));
    }
    @Test
    void calculer_total_quantite_null_Test(){
        assertThrows(IllegalArgumentException.class, ()-> calculator.calculateTotal(10, 0));
    }
    @Test
    void apply_discount_rate_null_Test(){
        assertEquals(500, calculator.applyDiscount(500, 0));
    }
    @Test
    void apply_discount_rate_cent_Test(){
        assertEquals(0, calculator.applyDiscount(500, 100));
    }
    @Test
    void apply_discount_amount_negatif_Test(){
        assertThrows(IllegalArgumentException.class, ()-> calculator.applyDiscount(-100, 10));
    }
    @Test
    void apply_discount_rate_negative_Test(){
        assertThrows(IllegalArgumentException.class, ()-> calculator.applyDiscount(100, -1));
    }
    @Test
    void apply_discount_rate_superieur_cent_Test(){
        assertThrows(IllegalArgumentException.class, ()-> calculator.applyDiscount(100, 101));
    }
}
