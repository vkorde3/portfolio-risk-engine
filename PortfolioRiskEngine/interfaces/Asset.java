public interface Asset {
    String getSymbol();
    double getExpectedReturn();
    double getVolatility();
    double getPrice();
    AssetType getAssetType();
}