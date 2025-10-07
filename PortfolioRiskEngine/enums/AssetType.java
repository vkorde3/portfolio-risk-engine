public enum AssetType {
    EQUITY("Stock"), BOND("Bond"), COMMODITY("Commodity"), REIT("Real Estate");
    
    private final String displayName;
    AssetType(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}