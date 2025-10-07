import java.util.*;

public interface PortfolioRebalancer {
    Portfolio rebalanceToWeights(Portfolio portfolio, Map<String, Double> targetWeights);
    Portfolio rebalanceByThreshold(Portfolio portfolio, double thresholdPercent);
    List<String> generateRebalancingReport(Portfolio portfolio, Portfolio rebalancedPortfolio);
}