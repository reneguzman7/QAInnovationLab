package com.nttdata.stepsdefinitions;

import com.nttdata.steps.InventorySteps;
import com.nttdata.steps.LoginSteps;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.*;

public class LoginStepsDef {

    private WebDriver driver;
    private LoginSteps loginSteps;
    private InventorySteps inventorySteps;
    private String resultadoEsperado;

    @Dado("estoy en la página de la tienda")
    public void estoy_en_la_pagina_de_la_tienda() {
        driver = getDriver();
        loginSteps = new LoginSteps(driver);
        inventorySteps = new InventorySteps(driver);
        loginSteps.openStoreHome();
        loginSteps.openLoginForm();
        screenShot();
    }

    @Y("me logueo con mi usuario {string} y clave {string}")
    public void me_logueo_con_mi_usuario_y_clave(String user, String password) {
        loginSteps.ingresoUsuarioYClave(user,password);
        screenShot();
    }

    @Entonces("valido la autentificación {string} con mensaje {string}")
    public void valido_la_autentificacion(String tipoResultado, String mensajeError) {
        this.resultadoEsperado = tipoResultado.toUpperCase();
        if ("EXITO".equals(this.resultadoEsperado)) {
            loginSteps.validarLoginExitoso();
        } else {
            loginSteps.validarLoginFallido(mensajeError);
        }
        screenShot();
    }

    @Cuando("navego a la categoria {string} y subcategoria {string}")
    public void navego_a_la_categoria_y_subcategoria(String categoria, String subcategoria) {
        if (!"EXITO".equals(resultadoEsperado)) {
            return;
        }
        inventorySteps.navegarACategoriaYSubcategoria(categoria, subcategoria);
        inventorySteps.validarCategoriaConProductos();
        screenShot();
    }

    @Cuando("agrego {int} unidades del primer producto al carrito")
    public void agrego_unidades_del_primer_producto_al_carrito(Integer unidades) {
        if (!"EXITO".equals(resultadoEsperado)) {
            return;
        }
        inventorySteps.agregarUnidadesDelPrimerProductoAlCarrito(unidades);
        screenShot();
    }

    @Entonces("valido en el popup la confirmación del producto agregado {string}")
    public void valido_en_el_popup_la_confirmacion_del_producto_agregado(String mensajeProductoAgregado) {
        if (!"EXITO".equals(resultadoEsperado)) {
            return;
        }
        inventorySteps.validarConfirmacionProductoAgregado(mensajeProductoAgregado);
        screenShot();
    }

    @Y("valido en el popup que el monto total sea calculado correctamente")
    public void valido_en_el_popup_que_el_monto_total_sea_calculado_correctamente() {
        if (!"EXITO".equals(resultadoEsperado)) {
            return;
        }
        inventorySteps.validarMontoTotalEnPopup();
        screenShot();
    }

    @Cuando("finalizo la compra")
    public void finalizo_la_compra() {
        if (!"EXITO".equals(resultadoEsperado)) {
            return;
        }
        inventorySteps.finalizarCompra();
        screenShot();
    }

    @Entonces("valido el titulo de la pagina del carrito {string}")
    public void valido_el_titulo_de_la_pagina_del_carrito(String tituloEsperadoCarrito) {
        if (!"EXITO".equals(resultadoEsperado)) {
            return;
        }
        inventorySteps.validarTituloCarrito(tituloEsperadoCarrito);
        screenShot();
    }

    @Y("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvo_a_validar_el_calculo_de_precios_en_el_carrito() {
        if (!"EXITO".equals(resultadoEsperado)) {
            return;
        }
        inventorySteps.validarCalculoPreciosEnCarrito();
        screenShot();
    }

    @Entonces("valido que no exista la categoria {string}")
    public void valido_que_no_exista_la_categoria(String categoriaInexistente) {
        inventorySteps.validarCategoriaNoDisponible(categoriaInexistente);
        screenShot();
    }
}
