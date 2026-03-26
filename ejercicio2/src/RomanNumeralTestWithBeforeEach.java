import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
public class RomanNumeralTestWithBeforeEach {
    private RomanNumeral roman;

    // Se ejecuta antes de cada prueba
    @BeforeEach
    public void initialize() {
        roman = new RomanNumeral();
        System.out.println("Se ejecuta antes de cada test");
    }

    @Test
    public void singleNumber() {
        int result = roman.convert("I");
        Assertions.assertEquals(1, result);
    }

    @Test
    public void numberWithManyDigits() {
        int result = roman.convert("VIII");
        Assertions.assertEquals(8, result);
    }

    @Test
    public void numberWithSubtractiveNotation() {
        int result = roman.convert("IV");
        Assertions.assertEquals(4, result);
    }

    @Test
    public void numberWithMixedValues() {
        int result = roman.convert("XLIV");
        Assertions.assertEquals(44, result);
    }
}
