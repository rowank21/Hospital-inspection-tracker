package q1.tests;

import org.junit.Assert;
import org.junit.Test;
import q1.PropertyCalculator;

/**
 * Unit tests for PropertyCalculator methods.
 * Uses JUnit 4 style (org.junit.Test and org.junit.Assert).
 */
public class PropertyCalculatorTest {

    @Test
    public void CalculateTotalPropertyPrices_ReturnsCorrectSum() {
        PropertyCalculator pc = new PropertyCalculator();
        double[] prices = {800000, 1500000, 2000000};
        double expected = 800000 + 1500000 + 2000000;
        Assert.assertEquals(expected, pc.totalPropertyPrices(prices), 0.001);
    }

    @Test
    public void TopProvince_ReturnsCorrectIndex() {
        PropertyCalculator pc = new PropertyCalculator();
        double[] totals = {4300000, 17500000, 3850000}; // Natal is highest (index 1)
        Assert.assertEquals(1, pc.topProvince(totals));
    }

    @Test
    public void TopProvince_EmptyArray_ReturnsMinusOne() {
        PropertyCalculator pc = new PropertyCalculator();
        double[] totals = {};
        Assert.assertEquals(-1, pc.topProvince(totals));
    }
}
