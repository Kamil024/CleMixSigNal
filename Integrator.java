public class Integrator {
    // Returns output in volts (V)
    public double calculate(double vin, double r, double c, double t) {
        // Vout = -(Vin * t) / (R * C)
        return -vin * t / (r * c);
    }
}