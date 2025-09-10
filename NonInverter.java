public class NonInverter {
    // Example: Calculate output voltage for a non-inverting amplifier
    public double calculate(double vin, double r1, double r2) {
        // Vout = Vin * (1 + R2/R1)
        return vin * (1 + (r2 / r1));
    }
}
