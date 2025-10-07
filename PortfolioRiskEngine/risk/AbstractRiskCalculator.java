import java.util.*;

public abstract class AbstractRiskCalculator implements RiskCalculator {
    protected Random random = new Random(42);
    protected static final int MONTE_CARLO_SIMULATIONS = 10000;
    
    protected double[] simulatePortfolioReturns(Portfolio portfolio, int horizon) {
        double[] returns = new double[MONTE_CARLO_SIMULATIONS];
        double[][] correlations = calculateCorrelationMatrix(portfolio);
        
        for (int i = 0; i < MONTE_CARLO_SIMULATIONS; i++) {
            double portfolioReturn = 0;
            List<PortfolioHolding> holdings = portfolio.getHoldings();
            
            for (int j = 0; j < holdings.size(); j++) {
                PortfolioHolding holding = holdings.get(j);
                double drift = holding.getAsset().getExpectedReturn();
                double volatility = holding.getAsset().getVolatility();
                double brownianMotion = random.nextGaussian();
                
                double assetReturn = drift + volatility * Math.sqrt(horizon) * brownianMotion;
                portfolioReturn += holding.getWeight() * assetReturn;
            }
            
            returns[i] = portfolioReturn;
        }
        
        Arrays.sort(returns);
        return returns;
    }
}