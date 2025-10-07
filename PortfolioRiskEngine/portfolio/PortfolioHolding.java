public class PortfolioHolding {
    private Asset asset;
    private double quantity;
    private double weight;
    
    public PortfolioHolding(Asset asset, double quantity, double weight) {
        this.asset = asset;
        this.quantity = quantity;
        this.weight = weight;
    }
    
    public Asset getAsset() { return asset; }
    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) { this.quantity = quantity; }
    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
    public double getValue() { return quantity * asset.getPrice(); }
    
    @Override
    public String toString() {
        return String.format("%s: %.2f shares (%.2f%%), Value=$%.2f", 
                           asset.getSymbol(), quantity, weight * 100, getValue());
    }
}