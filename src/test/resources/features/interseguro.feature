#language: es

Característica: Adquirir un paquete básico en la página web de Interseguro
  Yo, como usuario del vehiculo AAA123
  Quiero, adquirir un paquete de soat básico
  Para tener el auto asegurado con Interseguro

  Antecedentes:
    Dado que ingreso a la página de interseguro


  Esquema del escenario: Verificar ingreso de marca y modelo del vehículo exitoso en la web de Interseguro
    Dado que ingreso la placa "<placa>"
    Y hago click en el botón editar
    Cuando edito la marca del auto "<marca>"
    Y edito el modelo del auto "<modelo>"
    Entonces verifico que la información del vehículo sea "<marca>" "<modelo>"

  Ejemplos:
    | placa  | marca     | modelo    |
    | AAA123 | AB MOTORS | AB-150BXR |
    | BBB321 | TOYOTA    | Corolla   |

  Esquema del escenario: Verificar ingreso de marca del vehículo incorrecto en la web de Interseguro al insertar el modelo en el campo de marca
    Dado que ingreso la placa "<placa>"
    Y hago click en el botón editar
    Cuando edito la marca del auto "<modelo>"
    Entonces verifico

    Ejemplos:
      | placa  | modelo    |
      | AAA123 | AB-150BXR |
      | BBB321 | Corolla   |

  Esquema del escenario: Verificar la selección del paquete de SOAT más económico exitosa en la web de Interseguro
    Dado que ingreso la placa "<placa>"
    Cuando hago click en el botón del paquete de SOAT más económico
    Y hago click en el botón Continuar
    Entonces verifico que me encuentro en la pantalla "<nombrePantalla>"
    Y realizo captura de pantalla

    Ejemplos:
      | placa  | nombrePantalla    |
      | AAA123 | |
      | BBB321 | |