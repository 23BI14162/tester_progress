package com.saucedemo.pages;

import org.openqa.selenium.By;

public class ProductsPage extends BasePage{

    private By productsHeader = By.className("product_label");
    public boolean isProductHeaderDisplayed(){
        return find(productsHeader).isDisplayed();
    }

}
