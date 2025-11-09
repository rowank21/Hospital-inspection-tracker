package q1;

/**
 * Implements IProperty with simple, clear methods.
 * Keeps logic separated so tests can call methods directly.
 */
public class PropertyCalculator implements IProperty {

    @Override
    public double totalPropertyPrices(double[] propertyPrices) {
        double total = 0.0;
        // Sum each property price for this province
        for (double p : propertyPrices) {
            total += p;
        }
        return total;
    }

    @Override
    public int topProvince(double[] totals) {
        if (totals == null || totals.length == 0) return -1;
        int topIndex = 0;
        // Find the index with the highest total
        for (int i = 1; i < totals.length; i++) {
            if (totals[i] > totals[topIndex]) {
                topIndex = i;
            }
        }
        return topIndex;
    }
}
