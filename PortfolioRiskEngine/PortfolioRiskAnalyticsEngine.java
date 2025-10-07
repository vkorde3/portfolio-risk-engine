// FILE: PortfolioRiskAnalyticsEngine.java
import java.util.*;

public class PortfolioRiskAnalyticsEngine {
    public static void main(String[] args) {
        System.out.println("=== Portfolio Risk Analytics Engine with Optimization ===\n");
        
        // Create assets
        Equity apple = new Equity("AAPL", 0.12, 0.18, 150.0, "Technology", 2.5e12);
        Equity microsoft = new Equity("MSFT", 0.11, 0.16, 320.0, "Technology", 2.3e12);
        Bond govBond = new Bond("UST10Y", 0.04, 0.08, 100.0, 0.04, 8.5, 0.99);
        Commodity gold = new Commodity("GLD", 0.06, 0.15, 180.0, "Precious Metal");
        
        // Create portfolio
        Portfolio portfolio = new Portfolio("Balanced Growth Portfolio", 0.03);
        portfolio.addHolding(apple, 100);
        portfolio.addHolding(microsoft, 50);
        portfolio.addHolding(govBond, 200);
        portfolio.addHolding(gold, 75);
        
        System.out.println(portfolio);
        
        // Risk Analysis
        System.out.println("\n=== RISK ANALYSIS ===");
        RiskCalculator riskCalc = new MonteCarloRiskCalculator();
        double var95 = riskCalc.calculateVaR(portfolio, 0.95, 1);
        double cvar95 = riskCalc.calculateCVaR(portfolio, 0.95, 1);
        System.out.printf("Value at Risk (95%% confidence): %.2f%%\n", var95 * 100);
        System.out.printf("Conditional VaR (95%% confidence): %.2f%%\n", cvar95 * 100);
        
        // Portfolio Optimization
        System.out.println("\n=== PORTFOLIO OPTIMIZATION ===");
        PortfolioOptimizer optimizer = new ModernPortfolioOptimizer();
        Portfolio optimizedMaxSharpe = optimizer.optimizeForMaxSharpeRatio(portfolio, 0.03);
        Portfolio optimizedMinVar = optimizer.optimizeForMinVariance(portfolio);
        Portfolio optimizedTarget = optimizer.optimizeForTargetReturn(portfolio, 0.08);
        
        System.out.println("\nOptimized for Max Sharpe Ratio:");
        System.out.println(optimizedMaxSharpe);
        
        System.out.println("\nOptimized for Min Variance:");
        System.out.println(optimizedMinVar);
        
        System.out.println("\nOptimized for Target Return (8%):");
        System.out.println(optimizedTarget);
        
        // Portfolio Rebalancing
        System.out.println("\n=== PORTFOLIO REBALANCING ===");
        PortfolioRebalancer rebalancer = new DynamicPortfolioRebalancer();
        
        Map<String, Double> targetWeights = new HashMap<>();
        targetWeights.put("AAPL", 0.30);
        targetWeights.put("MSFT", 0.25);
        targetWeights.put("UST10Y", 0.35);
        targetWeights.put("GLD", 0.10);
        
        Portfolio rebalanced = rebalancer.rebalanceToWeights(portfolio, targetWeights);
        List<String> report = rebalancer.generateRebalancingReport(portfolio, rebalanced);
        report.forEach(System.out::println);
        
        // Threshold-based rebalancing
        System.out.println("\n=== THRESHOLD-BASED REBALANCING (5% threshold) ===");
        Portfolio thresholdRebalanced = rebalancer.rebalanceByThreshold(portfolio, 0.05);
        List<String> thresholdReport = rebalancer.generateRebalancingReport(portfolio, thresholdRebalanced);
        thresholdReport.forEach(System.out::println);
    }
}