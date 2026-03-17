package com.nttdata.page;

import org.openqa.selenium.By;

public class InventoryPage {

    public static By productsTitle = By.cssSelector("h1.h1");
    public static By itemsCards = By.cssSelector("article.product-miniature");

    public static By menuCategory(String category) {
        String slug = category.trim().toLowerCase().replace(" ", "-");
        return By.xpath("//div[@id='_desktop_top_menu']//a[contains(@class,'dropdown-item') and contains(@href,'-" + slug + "') and not(contains(@class,'dropdown-submenu'))]");
    }

    public static By menuSubCategory(String subCategory) {
        return By.xpath("//section[@id='main']//a[contains(@class,'subcategory-name') and normalize-space(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'))='" + subCategory.trim().toLowerCase() + "']");
    }

    public static By firstProductCard = By.cssSelector("article.product-miniature:first-of-type a.product-thumbnail");
    public static By unitPrice = By.cssSelector("span.current-price-value");
    public static By quantityInput = By.id("quantity_wanted");
    public static By quantityUpButton = By.cssSelector("button.bootstrap-touchspin-up");
    public static By addToCartButton = By.cssSelector("button.add-to-cart");

    public static By addSuccessText = By.cssSelector("#myModalLabel");
    public static By modalTotal = By.cssSelector("p.product-total span.value");
    public static By proceedToCheckout = By.cssSelector("div.cart-content-btn a.btn.btn-primary");

    public static By cartTitle = By.cssSelector("h1.h1");
    public static By cartProductSubtotal = By.cssSelector("#cart-subtotal-products span.value");
}
