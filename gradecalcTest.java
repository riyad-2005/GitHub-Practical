// import org.junit.Assert;
// import org.junit.Test;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.DisplayName;

// public class gradecalcTest {
//     gradecalc grCalcul
// }

import org.junit.Assert;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

public class gradecalcTest {

    gradecalc grCalculation = new gradecalc();

    @BeforeEach
    void setUp() {
        grCalculation = new gradecalc();
    }

    @Test
    @DisplayName("Tests for if else if")
    public void testforO() {

        Assert.assertEquals("O", grCalculation.grade(99));
        System.out.println("Grade O...");

        Assert.assertNotEquals("A", grCalculation.grade(99));
        System.out.println("Grade O not A");
    }

    @Test
    public void testforAA() {

        Assert.assertEquals("A+", grCalculation.grade(85));
        System.out.println("Grade A+");
    }

    @Test
    public void tesforA(){
        Assert.assertEquals("A", grCalculation.grade(79));
        System.out.println("Grade A");

    }

     @Test
    public void tesforB(){
        Assert.assertEquals("B", grCalculation.grade(69));
        System.out.println("Grade B");

    }

     @Test
    public void tesforC(){
        Assert.assertEquals("C", grCalculation.grade(59));
        System.out.println("Grade C");

    }

    @Test
    public void tesforD(){
        Assert.assertEquals("D", grCalculation.grade(45));
        System.out.println("Grade D");

    }

     @Test
    public void tesforFBorderCase(){
        Assert.assertEquals("F", grCalculation.grade(39));
        System.out.println("Grade F Border Case");

    }

     @Test
    public void tesforF(){
        Assert.assertEquals("F", grCalculation.grade(10));
        System.out.println("Grade F");

    }

     @Test
    public void tesforFZero(){
        Assert.assertEquals("F", grCalculation.grade(0));
        System.out.println("Grade F for zero...");

    }

     @Test
    public void tesforNegNum(){
        Assert.assertThrows(IllegalArgumentException.class,() -> {
            grCalculation.grade(-11);
        });
        System.out.println("Text for negative number");

    };
}