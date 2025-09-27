package functions;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IdentityFunctionTest {

    @Test
    void TestApply(){
        IdentityFunction n = new IdentityFunction();
        assertEquals(5.0, n.apply(5.0));
        assertEquals(-6.4, n.apply(-6.4));
    }

}