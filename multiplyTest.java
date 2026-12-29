import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class multiplyTest {

    multiply mul = new multiply();

    @Test
    public void testMultiplication() {

        assertNotEquals(10, mul.multiplyNumbers(4, 3));

        assertNotEquals(15, mul.multiplyNumbers(5, 5));

        assertNotEquals(20, mul.multiplyNumbers(6, 4));
    }
}