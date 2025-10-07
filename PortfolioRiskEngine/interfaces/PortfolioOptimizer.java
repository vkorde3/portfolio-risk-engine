public interface PortfolioOptimizer {
    Portfolio optimizeForMaxSharpeRatio(Portfolio portfolio, double riskFreeRate);
    Portfolio optimizeForMinVariance(Portfolio portfolio);
    Portfolio optimizeForTargetReturn(Portfolio portfolio, double targetReturn);
}