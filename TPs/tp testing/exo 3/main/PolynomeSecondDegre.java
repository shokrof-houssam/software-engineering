public class PolynomeSecondDegre {

    /**
     * Calculates the real roots of the quadratic equation aX^2 + bX + c = 0.
     *
     * @return double[] containing 0, 1, or 2 real roots.
     * @throws IllegalArgumentException if a == 0 (not a quadratic polynomial).
     */
    public double[] calculerRacines(double a, double b, double c) {
        if (a == 0) {
            throw new IllegalArgumentException("Coefficient 'a' cannot be zero for a second-degree polynomial.");
        }

        double delta = (b * b) - (4 * a * c);

        if (delta > 0) {
            double x1 = (-b - Math.sqrt(delta)) / (2 * a);
            double x2 = (-b + Math.sqrt(delta)) / (2 * a);
            return new double[]{x1, x2};
        } else if (delta == 0) {
            double x = -b / (2 * a);
            return new double[]{x};
        } else {
            return new double[]{}; // No real roots
        }
    }
}
