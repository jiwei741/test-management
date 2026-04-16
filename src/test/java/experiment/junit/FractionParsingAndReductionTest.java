package experiment.junit;

import org.apache.commons.lang3.math.Fraction;
import org.junit.Assert;
import org.junit.Test;

public class FractionParsingAndReductionTest {

    @Test
    public void testGetFractionParsesMixedNumber() {
        Assert.assertEquals("7/2", Fraction.getFraction("3 1/2").toString());
    }

    @Test
    public void testReduceSimplifiesCommonDivisor() {
        Assert.assertEquals("2/3", Fraction.getFraction(8, 12).reduce().toString());
    }

    @Test
    public void testReduceSimplifiesNegativeFraction() {
        Assert.assertEquals("-2/3", Fraction.getFraction(-6, 9).reduce().toString());
    }
}
