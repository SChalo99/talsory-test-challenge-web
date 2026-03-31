#language: es

Característica: Adquirir un paquete básico en la página web de Interseguro
  Yo, como usuario del vehiculo AAA123
  Quiero, adquirir un paquete de soat básico
  Para tener el auto asegurado con Interseguro

  Antecedentes:
    Dado que ingreso a la página de interseguro

  @test-1 @happy
  Esquema del escenario: Verificar ingreso de marca y modelo del vehículo exitoso en la web de Interseguro
    Dado que ingreso la placa "<placa>"
    Y hago click en el botón editar
    Cuando edito la marca del auto "<marca>"
    Y edito el modelo del auto "<modelo>"
    Entonces verifico que la información del vehículo sea "<marca>" "<modelo>"

  Ejemplos:
    | placa  | marca     | modelo           |
    | AAA123 | AB MOTORS | AB-150BXR        |
    | BBB321 | TOYOTA    | COROLA 1-6       |

  @test-2 @unhappy
  Esquema del escenario: Verificar ingreso de marca del vehículo incorrecto en la web de Interseguro al insertar nombre de marca inválido
    Dado que ingreso la placa "<placa>"
    Y hago click en el botón editar
    Cuando edito la marca del auto "<marca>" incorrecto
    Entonces verifico que no hay marcas con ese nombre "<marca>"
    Y el botón continuar esta desabilitado

    Ejemplos:
      | placa  | marca        |
      | AAA123 | askANSOASNOA |
      | BBB321 | S@S123      |

  @test-3 @unhappy
  Esquema del escenario: Verificar ingreso de marca del vehículo incorrecto en la web de Interseguro al insertar nombre de modelo inválido
    Dado que ingreso la placa "<placa>"
    Y hago click en el botón editar
    Cuando edito el modelo del auto "<modelo>" incorrecto
    Entonces verifico que no hay modelos con ese nombre "<modelo>"
    Y el botón continuar esta desabilitado


    Ejemplos:
      | placa  | modelo       |
      | AAA123 | askANSOASNOA |
      | BBB321 | S@S123      |

  @test-4 @happy
  Esquema del escenario: Verificar la selección del paquete de SOAT más económico exitosa en la web de Interseguro
    Dado que ingreso la placa "<placa>"
    Cuando hago click en el botón del paquete de SOAT más económico
    Y hago click en el botón Continuar
    Entonces verifico que me encuentro en la pantalla "<nombrePantalla>"
    Y verifico que el precio sea "<price>"
    Y realizo captura de pantalla

    Ejemplos:
      | placa  | nombrePantalla         | price |
      | AAA123 | Elige un medio de pago | S/64  |