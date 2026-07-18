/* FRANCE ATAYAN
    CPW 140
    Assignment #3 - Shipping Quote Calculator
    This program calculates the final shipping cost of a package using nested helper methods,
    enforcing a 5-method architectural plan.
*/
public class ShippingQuoteCalculator {

    public static void main(String[] args) {
        // Package definition (example values — you can change these)
        double weight = 12.5;   // pounds
        double length = 20.0;   // inches
        double width  = 15.0;   // inches
        double height = 10.0;   // inches

        // Compute required values using our planned methods
        double volume = computeVolume(length, width, height);
        double sizeFactor = computeSizeFactor(volume);
        double finalCost = computeFinalCost(weight, sizeFactor);

        // Output results
        printQuote(volume, sizeFactor, finalCost);
    }

    // --------------------------------------------------
    //                 METHOD DEFINITIONS
    // --------------------------------------------------

    // Method 1: Calculates volume in cubic inches
    public static double computeVolume(double length, double width, double height) {
        return length * width * height;
    }

    // Method 2: Computes cube root of volume (size factor) - Math Method #1
    public static double computeSizeFactor(double volume) {
        return Math.cbrt(volume);
    }

    // Method 3: Computes final shipping cost
    public static double computeFinalCost(double weight, double sizeFactor) {
        double baseCost = 5.00;
        double weightRate = 0.75;
        double sizeRate = 0.40;

        return baseCost
                + (weight * weightRate)
                + (sizeFactor * sizeRate);
    }

    // Method 4: Rounds a raw decimal value to two decimal places - Math Method #2
    public static double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    // Method 5: Prints formatted shipping quote to the console
    public static void printQuote(double volume, double sizeFactor, double finalCost) {
        // We round the values using our dedicated Method 4 helper
        double roundedVolume = roundToTwoDecimals(volume);
        double roundedSize = roundToTwoDecimals(sizeFactor);
        double roundedCost = roundToTwoDecimals(finalCost);

        System.out.println("----- SHIPPING QUOTE -----");
        System.out.println("Volume: " + roundedVolume + " cubic inches");
        System.out.println("Size Factor (cube root): " + roundedSize);
        System.out.println("Estimated Cost: $" + roundedCost);
    }
}