import java.util.*;

public class MonteCarloRiskCalculator extends AbstractRiskCalculator {
    @Override
    public double calculateVaR(Portfolio portfolio, double confidenceLevel, int horizon) {
        double[] returns = simulatePortfolioReturns(portfolio, horizon);
        int index = (int) ((1 - confidenceLevel) * MONTE_CARLO_SIMULATIONS);
        return returns[Math.max(0, index)];
    }
    
    @Override
    public double calculateCVaR(Portfolio portfolio, double confidenceLevel, int horizon) {
        double[] returns = simulatePortfolioReturns(portfolio, horizon);
        int index = (int) ((1 - confidenceLevel) * MONTE_CARLO_SIMULATIONS);
        return Arrays.stream(returns, 0, Math.max(1, index))
                .average().orElse(0);
    }
    
    @Override
    public double[][] calculateCorrelationMatrix(Portfolio portfolio) {
        List<PortfolioHolding> holdings = portfolio.getHoldings();
        int n = holdings.size();
        double[][] correlation = new double[n][n];
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    correlation[i][j] = 1.0;
                } else {
                    correlation[i][j] = 0.4 + 0.1 * Math.random();
                }
            }
        }
        
        return correlation;
    }
}
