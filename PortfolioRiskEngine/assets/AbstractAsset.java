import java.util.*;

public abstract class AbstractAsset implements Asset {
    protected String symbol;
    protected double expectedReturn;
    protected double volatility;
    protected double price;
    protected AssetType assetType;
    protected Map<String, Double> historicalReturns;
    
    public AbstractAsset(String symbol, double expectedReturn, double volatility, 
                        double price, AssetType assetType) {
        this.symbol = symbol;
        this.expectedReturn = expectedReturn;
        this.volatility = volatility;
        this.price = price;
        this.assetType = assetType;
        this.historicalReturns = new HashMap<>();
    }
    
    @Override
    public String getSymbol() { return symbol; }
    
    @Override
    public double getExpectedReturn() { return expectedReturn; }
    
    @Override
    public double getVolatility() { return volatility; }
    
    @Override
    public double getPrice() { return price; }
    
    @Override
    public AssetType getAssetType() { return assetType; }
    
    public void addHistoricalReturn(String date, double returnValue) {
        historicalReturns.put(date, returnValue);
    }
    
    public Map<String, Double> getHistoricalReturns() { return historicalReturns; }
    
    @Override
    public String toString() {
        return String.format("%s (%s): Price=$%.2f, ExpReturn=%.2f%%, Vol=%.2f%%", 
                           symbol, assetType.getDisplayName(), price, expectedReturn * 100, volatility * 100);
    }
}
