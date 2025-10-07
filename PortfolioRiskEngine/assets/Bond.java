public class Bond extends AbstractAsset {
    private double yieldToMaturity;
    private double duration;
    private double creditRating;
    
    public Bond(String symbol, double expectedReturn, double volatility, 
                double price, double ytm, double duration, double rating) {
        super(symbol, expectedReturn, volatility, price, AssetType.BOND);
        this.yieldToMaturity = ytm;
        this.duration = duration;
        this.creditRating = rating;
    }
    
    public double getYieldToMaturity() { return yieldToMaturity; }
    public double getDuration() { return duration; }
    public double getCreditRating() { return creditRating; }
}