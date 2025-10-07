public interface RiskCalculator {
    double calculateVaR(Portfolio portfolio, double confidenceLevel, int horizon);
    double calculateCVaR(Portfolio portfolio, double confidenceLevel, int horizon);
    double[][] calculateCorrelationMatrix(Portfolio portfolio);
}