# Pastelería
Pastelería que vende 2 tipos de productos: tortas y cupcakes.

## C1: Elemento principal con subtipos

- **Elemento principal:** `Producto`
    - código
    - nombre
    - cantidad
    - precioBase
    - id_tipo (llave foránea a la tabla `tipo`)
- **Subtipo 1:** `Torta`
    - relleno (manjar, frambuesa y chocolate)
    - masa
- **Subtipo 2:** `Cupcake`
    - cobertura
    - conCajaRegalo
- **Tabla tipo:** `Tipo`
    - id
    - nombre ("Torta", "Cupcake")

## C2: Valor calculado por tipo (polimorfismo)

- **Precio:** método `getPrecioFinal()` que ambos subtipos sobrescriben
- **Reglas:**
    - **Torta:** (precioBase + 3.000 si el relleno es frambuesa) * cantidad
    - **Cupcake:** (precioBase * cantidad) + 2.000 si lleva caja de regalo

## C3: Comportamiento común (interfaz)

- **Interfaz `InterfazCupcake`:**
    - `llevaCajaRegalo()`
    - `registrarCajaRegalo()`
    - `calcularDescuento()`
- Solo la implementa la clase `Cupcake`

## C4: Entidad relacionada (colaboración entre objetos y relación de uno a muchos)

- **Cliente:**
    - rut
    - nombreCompleto
    - telefono
- Un cliente puede tener varios productos y cada `Producto` pertenece a un `Cliente`
- En la base de datos, el RUT es llave primaria de `Cliente` y llave foránea en `Producto`

## C5: Identificador único (validación de formato)

- Formato: `PRO` + 4 dígitos
- Ejemplos válidos: `PRO0000`, `PRO0001`