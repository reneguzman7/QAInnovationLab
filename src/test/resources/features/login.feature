#language: es
Característica: Regresion de autenticacion y compra en tienda

  @test
  Escenario: Credenciales validas permiten completar compra
    Dado estoy en la página de la tienda
    Y me logueo con mi usuario "rene.guzman@epn.edu.ec" y clave "Hola1234!7"
    Entonces valido la autentificación "EXITO" con mensaje ""
    Cuando navego a la categoria "CLOTHES" y subcategoria "MEN"
    Y agrego 2 unidades del primer producto al carrito
    Entonces valido en el popup la confirmación del producto agregado "Product successfully added to your shopping cart"
    Y valido en el popup que el monto total sea calculado correctamente
    Cuando finalizo la compra
    Entonces valido el titulo de la pagina del carrito "Shopping Cart"
    Y vuelvo a validar el calculo de precios en el carrito

  @test
  Escenario: Credenciales invalidas bloquean acceso a la pantalla principal
    Dado estoy en la página de la tienda
    Y me logueo con mi usuario "test@epn.edu.ec" y clave "prueba1!"
    Entonces valido la autentificación "FALLO" con mensaje "Authentication failed."

  @test
  Escenario: Categoria inexistente detiene el flujo sin continuar la compra
    Dado estoy en la página de la tienda
    Y me logueo con mi usuario "rene.guzman@epn.edu.ec" y clave "Hola1234!7"
    Entonces valido la autentificación "EXITO" con mensaje ""
    Y valido que no exista la categoria "CELLPHONES"
