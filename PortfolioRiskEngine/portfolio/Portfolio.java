import java.util.*;

public class Portfolio {
    private String portfolioName;
    private List<PortfolioHolding> holdings;
    private double totalValue;
    private double riskFreeRate;
    private Map<String, Double> correlationMatrix;
    
    public Portfolio(String name, double riskFreeRate) {
        this.portfolioName = name;
        this.holdings = new ArrayList<>();
        this.riskFreeRate = riskFreeRate;
        this.correlationMatrix = new HashMap<>();
    }
    
    public void addHolding(Asset asset, double quantity) {
        holdings.add(new PortfolioHolding(asset, quantity, 0));
        updateWeights();
    }
    
    public void removeHolding(String symbol) {
        holdings.removeIf(h -> h.getAsset().getSymbol().equals(symbol));
        updateWeights();
    }
    
    private void updateWeights() {
        totalValue = holdings.stream().mapToDouble(PortfolioHolding::getValue).sum();
        if (totalValue > 0) {
            holdings.forEach(h -> h.setWeight(h.getValue() / totalValue));
        }
    }
    
    public double getPortfolioExpectedReturn() {
        return holdings.stream()
                .mapToDouble(h -> h.getWeight() * h.getAsset().getExpectedReturn())
                .sum();
    }
    
    public double getPortfolioVolatility() {
        double variance = 0;
        for (int i = 0; i < holdings.size(); i++) {
            for (int j = 0; j < holdings.size(); j++) {
                double correlation = getCorrelation(i, j);
                double weight_i = holdings.get(i).getWeight();
                double weight_j = holdings.get(j).getWeight();
                double vol_i = holdings.get(i).getAsset().getVolatility();
                double vol_j = holdings.get(j).getAsset().getVolatility();
                
                variance += weight_i * weight_j * vol_i * vol_j * correlation;
            }
        }
        return Math.sqrt(Math.max(0, variance));
    }
    
    public double getSharpeRatio() {
        double portReturn = getPortfolioExpectedReturn();
        double portVol = getPortfolioVolatility();
        return portVol > 0 ? (portReturn - riskFreeRate) / portVol : 0;
    }
    
    private double getCorrelation(int i, int j) {
        if (i == j) return 1.0;
        String key = Math.min(i, j) + "-" + Math.max(i, j);
        return correlationMatrix.getOrDefault(key, 0.5);
    }
    
    public void setCorrelationMatrix(Map<String, Double> correlations) {
        this.correlationMatrix = correlations;
    }
    
    public String getPortfolioName() { return portfolioName; }
    public List<PortfolioHolding> getHoldings() { return new ArrayList<>(holdings); }
    public double getTotalValue() { 
        updateWeights();
        return totalValue; 
    }
    public double getRiskFreeRate() { return riskFreeRate; }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Portfolio: ").append(portfolioName).append(" ===\n");
        sb.append(String.format("Total Value: $%.2f\n", getTotalValue()));
        sb.append(String.format("Expected Return: %.2f%%\n", getPortfolioExpectedReturn() * 100));
        sb.append(String.format("Volatility: %.2f%%\n", getPortfolioVolatility() * 100));
        sb.append(String.format("Sharpe Ratio: %.4f\n", getSharpeRatio()));
        sb.append("\nHoldings:\n");
        holdings.forEach(h -> sb.append("  ").append(h).append("\n"));
        return sb.toString();
    }
}