import java.util.*;
import java.util.stream.Collectors;

public class DynamicPortfolioRebalancer implements PortfolioRebalancer {
    @Override
    public Portfolio rebalanceToWeights(Portfolio portfolio, Map<String, Double> targetWeights) {
        Portfolio rebalanced = new Portfolio(portfolio.getPortfolioName(), 
                                           portfolio.getRiskFreeRate());
        
        portfolio.getHoldings().forEach(holding -> {
            String symbol = holding.getAsset().getSymbol();
            double targetWeight = targetWeights.getOrDefault(symbol, 0.0);
            double totalValue = portfolio.getTotalValue();
            double targetValue = targetWeight * totalValue;
            double quantity = targetValue / holding.getAsset().getPrice();
            
            rebalanced.addHolding(holding.getAsset(), quantity);
        });
        
        return rebalanced;
    }
    
    @Override
    public Portfolio rebalanceByThreshold(Portfolio portfolio, double thresholdPercent) {
        Portfolio rebalanced = new Portfolio(portfolio.getPortfolioName(), 
                                           portfolio.getRiskFreeRate());
        List<PortfolioHolding> holdings = portfolio.getHoldings();
        int n = holdings.size();
        double targetWeight = 1.0 / n;
        
        for (PortfolioHolding holding : holdings) {
            double currentWeight = holding.getWeight();
            double difference = Math.abs(currentWeight - targetWeight);
            
            if (difference > thresholdPercent) {
                double quantity = (targetWeight * portfolio.getTotalValue()) / 
                                holding.getAsset().getPrice();
                rebalanced.addHolding(holding.getAsset(), quantity);
            } else {
                rebalanced.addHolding(holding.getAsset(), holding.getQuantity());
            }
        }
        
        return rebalanced;
    }
    
    @Override
    public List<String> generateRebalancingReport(Portfolio original, Portfolio rebalanced) {
        List<String> report = new ArrayList<>();
        report.add("=== REBALANCING REPORT ===");
        report.add(String.format("Original Portfolio - Return: %.2f%%, Volatility: %.2f%%, Sharpe: %.4f",
                               original.getPortfolioExpectedReturn() * 100,
                               original.getPortfolioVolatility() * 100,
                               original.getSharpeRatio()));
        report.add(String.format("Rebalanced Portfolio - Return: %.2f%%, Volatility: %.2f%%, Sharpe: %.4f",
                               rebalanced.getPortfolioExpectedReturn() * 100,
                               rebalanced.getPortfolioVolatility() * 100,
                               rebalanced.getSharpeRatio()));
        report.add("\nPosition Changes:");
        
        Map<String, PortfolioHolding> origMap = original.getHoldings().stream()
                .collect(Collectors.toMap(h -> h.getAsset().getSymbol(), h -> h));
        
        rebalanced.getHoldings().forEach(newHolding -> {
            PortfolioHolding oldHolding = origMap.get(newHolding.getAsset().getSymbol());
            if (oldHolding != null) {
                double weightChange = (newHolding.getWeight() - oldHolding.getWeight()) * 100;
                report.add(String.format("  %s: %.2f%% -> %.2f%% (Change: %+.2f%%)",
                                       newHolding.getAsset().getSymbol(),
                                       oldHolding.getWeight() * 100,
                                       newHolding.getWeight() * 100,
                                       weightChange));
            }
        });
        
        return report;
    }
}
