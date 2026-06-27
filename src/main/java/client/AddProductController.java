package client;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import shared.Product;

public class AddProductController {

    @FXML
    public TextField txtName;

    @FXML
    public TextField txtPrice;

    @FXML
    public TextField txtDescription;

    @FXML
    public void onSaveProductClick() {
       String name = txtName.getText();
        String price = txtPrice.getText();
        String description = txtDescription.getText();
        Product newProduct = new Product(name, price, description);
        System.out.println("محصول جدید با موفقیت ساخته شد:");
        System.out.println("نام: " + newProduct.name);
        System.out.println("قیمت: " + newProduct.price);
    }
}