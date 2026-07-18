# Shipping Quote Calculator Design

## 1. Cost Formula Description
This program calculates the final shipping cost of a package based on its physical weight and dimensions. To ensure that bulky or awkwardly shaped items are priced fairly even if they are lightweight, we utilize a custom Size Factor based on geometric volume attributes.

### Chosen Size Factor
We have chosen **Option 1: Cube Root of Volume**. 
* **Formula:** `sizeFactor = Math.cbrt(volume)`
* **Why:** Taking the cube root of the total volume provides a normalized linear scale parameter representing the effective dimensional boundary of the box, preventing massive packages from scaling the price out of reasonable bounds metrics.

### Cost Component Breakdown
1. **Base Cost:** A flat charge of `$5.00` to cover basic processing fees.
2. **Weight Component:** Evaluated at `$0.75` per pound.
3. **Size Component:** Evaluated at `$0.40` per linear dimensional factor unit.

### Full Mathematical Formula
$$finalCost = baseCost + (weight \cdot weightRate) + (sizeFactor \cdot sizeRate)$$

Where:
* `baseCost = 5.00`
* `weightRate = 0.75`
* `sizeRate = 0.40`
* `sizeFactor` is the cube root of the package volume.

---

## 2. Method Plan
Our program is modularly structured with the following static helper methods:

### `computeVolume`
* **Description:** Computes the total cubic volume of the package.
* **Inputs:** `double length`, `double width`, `double height`.
* **Output:** The volume in cubic inches.
* **Return Type:** `double`.

### `computeSizeFactor`
* **Description:** Computes the package's normalized dimensional size factor using a cube root calculation.
* **Inputs:** `double volume`.
* **Output:** The size factor value.
* **Return Type:** `double`.

### `computeFinalCost`
* **Description:** Applies the cost component breakdown formula to determine the final raw shipping estimate.
* **Inputs:** `double weight`, `double sizeFactor`.
* **Output:** The raw final shipping cost.
* **Return Type:** `double`.

### `roundToTwoDecimals`
* **Description:** Rounds final calculated cost and volume metrics to a clean decimal scale using `Math.round` at the very end to protect precision boundaries.
* **Inputs:** `double value`.
* **Output:** The value rounded to two decimal places.
* **Return Type:** `double`.

### `printQuote`
* **Description:** Handles programmatic display formatting, invoking the rounding method to print clean outputs straight to the system console.
* **Inputs:** `double volume`, `double sizeFactor`, `double finalCost`.
* **Output:** None.
* **Return Type:** `void`.