package client;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainController {
    @FXML
    public void onAddProductClick() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/add-product-view.fxml"));
            Parent root = fxmlLoader.load();
            Stage stage = new Stage();
            stage.setTitle("ثبت محصول جدید");
            stage.setScene(new Scene(root, 400, 300));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    public void onTradeRequestClick() {
        try {
            // لود کردن فایل فرم معامله
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/trade-request-view.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = new Stage();
            stage.setTitle("ثبت درخواست معامله");
            stage.setScene(new Scene(root, 400, 300));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("خطا در باز کردن صفحه معامله!");
        }
    }
}