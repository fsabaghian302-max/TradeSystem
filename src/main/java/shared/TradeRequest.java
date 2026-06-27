package shared;

public class TradeRequest {
    public String productId;
    public String requesterName;
    public String proposedPrice;

 public TradeRequest(String productId, String requesterName, String proposedPrice) {
        this.productId = productId;
        this.requesterName = requesterName;
        this.proposedPrice = proposedPrice;
    }
}