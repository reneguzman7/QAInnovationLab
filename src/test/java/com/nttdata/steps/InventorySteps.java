package com.nttdata.steps;

import com.nttdata.page.InventoryPage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.List;

public class InventorySteps {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private BigDecimal expectedTotal = BigDecimal.ZERO;

    public InventorySteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void navegarACategoriaYSubcategoria(String categoria, String subCategoria) {
        wait.until(ExpectedConditions.elementToBeClickable(InventoryPage.menuCategory(categoria))).click();
        wait.until(ExpectedConditions.elementToBeClickable(InventoryPage.menuSubCategory(subCategoria))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(InventoryPage.productsTitle));
    }

    public void validarCategoriaConProductos() {
        List<WebElement> items = this.driver.findElements(InventoryPage.itemsCards);
        Assertions.assertFalse(items.isEmpty(), "La categoría no mostró productos.");
    }

    public void agregarUnidadesDelPrimerProductoAlCarrito(int unidades) {
        wait.until(ExpectedConditions.elementToBeClickable(InventoryPage.firstProductCard)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(InventoryPage.unitPrice));

        BigDecimal unitPrice = parseCurrency(this.driver.findElement(InventoryPage.unitPrice).getText());
        int clicks = Math.max(0, unidades - 1);
        for (int i = 0; i < clicks; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(InventoryPage.quantityUpButton)).click();
        }
        expectedTotal = unitPrice.multiply(BigDecimal.valueOf(unidades)).setScale(2, RoundingMode.HALF_UP);

        wait.until(ExpectedConditions.elementToBeClickable(InventoryPage.addToCartButton)).click();
    }

    public void validarConfirmacionProductoAgregado(String expectedMessage) {
        String modalText = wait.until(ExpectedConditions.visibilityOfElementLocated(InventoryPage.addSuccessText)).getText().trim();
        Assertions.assertTrue(modalText.contains(expectedMessage),
                "Mensaje del popup inesperado. Actual: " + modalText + " | Esperado contiene: " + expectedMessage);
    }

    public void validarMontoTotalEnPopup() {
        BigDecimal popupTotal = parseCurrency(wait.until(ExpectedConditions.visibilityOfElementLocated(InventoryPage.modalTotal)).getText());
        Assertions.assertEquals(0, expectedTotal.compareTo(popupTotal),
                "Total del popup incorrecto. Esperado: " + expectedTotal + " | Actual: " + popupTotal);
    }

    public void finalizarCompra() {
        wait.until(ExpectedConditions.elementToBeClickable(InventoryPage.proceedToCheckout)).click();
    }

    public void validarTituloCarrito(String expectedTitle) {
        String currentTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(InventoryPage.cartTitle)).getText().trim();
        Assertions.assertTrue(currentTitle.equalsIgnoreCase(expectedTitle),
                "Título del carrito inesperado. Actual: " + currentTitle + " | Esperado: " + expectedTitle);
    }

    public void validarCalculoPreciosEnCarrito() {
        BigDecimal cartSubtotal = parseCurrency(wait.until(ExpectedConditions.visibilityOfElementLocated(InventoryPage.cartProductSubtotal)).getText());
        Assertions.assertEquals(0, expectedTotal.compareTo(cartSubtotal),
                "Subtotal del carrito incorrecto. Esperado: " + expectedTotal + " | Actual: " + cartSubtotal);
    }

    public void validarCategoriaNoDisponible(String categoriaInexistente) {
        List<WebElement> categoryMatch = driver.findElements(InventoryPage.menuCategory(categoriaInexistente));
        Assertions.assertTrue(categoryMatch.isEmpty(), "La categoría inexistente sí aparece en el menú: " + categoriaInexistente);
    }

    private BigDecimal parseCurrency(String raw) {
        String normalized = raw.replaceAll("[^0-9,.]", "").replace(",", "");
        return new BigDecimal(normalized).setScale(2, RoundingMode.HALF_UP);
    }
}
