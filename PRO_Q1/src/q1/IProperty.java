package q1;

/**
 * Interface that defines property calculations we need.
 */
public interface IProperty {
    /**
     * Calculate total (sum) of the provided property prices.
     * @param propertyPrices array of prices (per type)
     * @return total sum
     */
    double totalPropertyPrices(double[] propertyPrices);

    /**
     * Determine index of top province (largest total).
     * @param totals array of totals for each province
     * @return index of top province
     */
    int topProvince(double[] totals);
}
