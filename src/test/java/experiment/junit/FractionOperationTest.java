package experiment.junit;

import org.apache.commons.lang3.math.Fraction;
import org.junit.Assert;
import org.junit.Test;

public class FractionOperationTest {

    @Test
    public void testMultiplyByReturnsReducedProduct() {
        Assert.assertEquals("3/5", Fraction.getFraction(2, 3).multiplyBy(Fraction.getFraction(9, 10)).toString());
    }

    @Test
    public void testAddReturnsExpectedSum() {
        Assert.assertEquals("1/2", Fraction.getFraction(1, 3).add(Fraction.getFraction(1, 6)).toString());
    }

    @Test
    public void testInvertPreservesNegativeSign() {
        Assert.assertEquals("-3/2", Fraction.getFraction(-2, 3).invert().toString());
    }
}
