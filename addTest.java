import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class addTest {

    add add_var = new add();

    @Test
    public void test1Add() {

        assertEquals(7, add_var.addnumbers(4, 3));

        assertEquals(-7, add_var.addnumbers(-4, -3));

        assertEquals(40, add_var.addnumbers(40, 0));
    }
}





// import org.junit.*;

// import org.junit.jupiter.api.Test;
// import static org.junit.jupiter.api.Assertions.assertEquals;
// public class addTest {

//     add add_var = new add();

//     @Test
//     public void test1Add() {

//         Assert.assertEquals(7, add_var.addnumbers(4, 3));

//         Assert.assertEquals(-7, add_var.addnumbers(-4, -3));

//         Assert.assertEquals(40, add_var.addnumbers(40, 0));
//     }
// }