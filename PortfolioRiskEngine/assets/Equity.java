public class Equity extends AbstractAsset {
    private String sectorName;
    private double marketCap;
    
    public Equity(String symbol, double expectedReturn, double volatility, 
                  double price, String sector, double marketCap) {
        super(symbol, expectedReturn, volatility, price, AssetType.EQUITY);
        this.sectorName = sector;
        this.marketCap = marketCap;
    }
    
    public String getSector() { return sectorName; }
    public double getMarketCap() { return marketCap; }
}