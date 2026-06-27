package client;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import shared.TradeRequest;

public class TradeRequestController {

    @FXML
    public TextField txtProductId;

    @FXML
    public TextField txtRequesterName;

    @FXML
    public TextField txtProposedPrice;

    @FXML
    public void onSendTradeRequestClick() {
       String productId = txtProductId.getText();
        String requesterName = txtRequesterName.getText();
        String proposedPrice = txtProposedPrice.getText();

        TradeRequest newRequest = new TradeRequest(productId, requesterName, proposedPrice);

        System.out.println("درخواست معامله جدید ثبت شد:");
        System.out.println("شناسه محصول: " + newRequest.productId);
        System.out.println("قیمت پیشنهادی: " + newRequest.proposedPrice);
    }
}