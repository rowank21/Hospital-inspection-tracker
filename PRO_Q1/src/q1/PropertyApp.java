package q1;

/**
 * Console application:
 * - stores average property type prices in a 2D array
 * - prints each province's quarterly types and total (R format)
 * - prints the top province by total average price
 */
public class PropertyApp {

    public static void main(String[] args) {
        // province names
        String[] provinces = {"Gauteng", "Natal", "Cape"};

        /*
         * 2D array layout: rows = provinces, columns = property types
         * property types order: flat, townhouse, house
         *
         * Note: amounts are in Rands (R), using doubles for currency.
         */
        double[][] prices = {
            {800000, 1500000, 2000000},   // Gauteng: flat, townhouse, house
            {700000, 1200000, 16000000},  // Natal  : flat, townhouse, house (as provided)
            {750000, 1300000, 1800000}    // Cape   : flat, townhouse, house
        };

        String[] types = {"Flat", "Townhouse", "House"};

        PropertyCalculator calc = new PropertyCalculator();

        // Print header
        System.out.printf("%-10s %-12s %-12s %-14s %-15s%n",
                "Province", types[0], types[1], types[2], "Total (R)");
        System.out.println("-----------------------------------------------------------------");

        // Calculate total per province and print rows
        double[] totals = new double[provinces.length];
        for (int i = 0; i < provinces.length; i++) {
            totals[i] = calc.totalPropertyPrices(prices[i]);
            System.out.printf("%-10s R%-11.2f R%-11.2f R%-13.2f R%-13.2f%n",
                    provinces[i], prices[i][0], prices[i][1], prices[i][2], totals[i]);
        }

        // Determine top province
        int topIndex = calc.topProvince(totals);
        if (topIndex >= 0) {
            System.out.println("\nTop province by total avg property price: " + provinces[topIndex]
                    + " (R" + String.format("%,.2f", totals[topIndex]) + ")");
        } else {
            System.out.println("No province data available.");
        }

        System.out.println("\nReport complete ✅");
    }
}
