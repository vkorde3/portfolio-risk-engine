public class Commodity extends AbstractAsset {
    private String commodityType;
    
    public Commodity(String symbol, double expectedReturn, double volatility, 
                     double price, String type) {
        super(symbol, expectedReturn, volatility, price, AssetType.COMMODITY);
        this.commodityType = type;
    }
    
    public String getCommodityType() { return commodityType; }
}