import java.util.*;

public class ModernPortfolioOptimizer implements PortfolioOptimizer {
    private Random random = new Random(42);
    private static final int ITERATIONS = 10000;
    
    @Override
    public Portfolio optimizeForMaxSharpeRatio(Portfolio original, double riskFreeRate) {
        Portfolio bestPortfolio = null;
        double bestSharpeRatio = Double.NEGATIVE_INFINITY;
        
        for (int i = 0; i < ITERATIONS; i++) {
            Portfolio candidate = generateRandomPortfolio(original);
            double sharpeRatio = candidate.getSharpeRatio();
            
            if (sharpeRatio > bestSharpeRatio) {
                bestSharpeRatio = sharpeRatio;
                bestPortfolio = candidate;
            }
        }
        
        return bestPortfolio != null ? bestPortfolio : original;
    }
    
    @Override
    public Portfolio optimizeForMinVariance(Portfolio original) {
        Portfolio bestPortfolio = null;
        double minVariance = Double.MAX_VALUE;
        
        for (int i = 0; i < ITERATIONS; i++) {
            Portfolio candidate = generateRandomPortfolio(original);
            double variance = Math.pow(candidate.getPortfolioVolatility(), 2);
            
            if (variance < minVariance) {
                minVariance = variance;
                bestPortfolio = candidate;
            }
        }
        
        return bestPortfolio != null ? bestPortfolio : original;
    }
    
    @Override
    public Portfolio optimizeForTargetReturn(Portfolio original, double targetReturn) {
        Portfolio bestPortfolio = null;
        double minDistance = Double.MAX_VALUE;
        
        for (int i = 0; i < ITERATIONS; i++) {
            Portfolio candidate = generateRandomPortfolio(original);
            double distance = Math.abs(candidate.getPortfolioExpectedReturn() - targetReturn);
            
            if (distance < minDistance && candidate.getPortfolioVolatility() > 0) {
                minDistance = distance;
                bestPortfolio = candidate;
            }
        }
        
        return bestPortfolio != null ? bestPortfolio : original;
    }
    
    private Portfolio generateRandomPortfolio(Portfolio original) {
        Portfolio newPortfolio = new Portfolio(original.getPortfolioName(), 
                                              original.getRiskFreeRate());
        List<PortfolioHolding> holdings = original.getHoldings();
        double[] weights = new double[holdings.size()];
        double sum = 0;
        
        for (int i = 0; i < weights.length; i++) {
            weights[i] = random.nextDouble();
            sum += weights[i];
        }
        
        for (int i = 0; i < weights.length; i++) {
            weights[i] /= sum;
            PortfolioHolding holding = holdings.get(i);
            double quantity = (weights[i] * original.getTotalValue()) / holding.getAsset().getPrice();
            newPortfolio.addHolding(holding.getAsset(), quantity);
        }
        
        return newPortfolio;
    }
}