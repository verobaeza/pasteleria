# \# Pastelería

# Pastelería que vende 2 tipos de productos: tortas y cupcakes.

#  

# \## C1: Elemento principal con subtipos

#  

# \- \*\*Elemento principal:\*\* `Producto`

# &#x20; - código

# &#x20; - nombre

# &#x20; - cantidad

# &#x20; - precioBase

# &#x20; - id\_tipo (llave foránea a la tabla `tipo`)

# \- \*\*Subtipo 1:\*\* `Torta`

# &#x20; - relleno (manjar, frambuesa y chocolate)

# &#x20; - masa

# \- \*\*Subtipo 2:\*\* `Cupcake`

# &#x20; - cobertura

# &#x20; - conCajaRegalo

# \- \*\*Tabla tipo:\*\* `Tipo`

# &#x20; - id

# &#x20; - nombre ("Torta", "Cupcake")

#  

# \## C2: Valor calculado por tipo (polimorfismo)

#  

# \- \*\*Precio:\*\* método `getPrecioFinal()` que ambos subtipos sobrescriben

# \- \*\*Reglas:\*\*

# &#x20; - \*\*Torta:\*\* (precioBase + 3.000 si el relleno es frambuesa) \* cantidad

# &#x20; - \*\*Cupcake:\*\* (precioBase \* cantidad) + 2.000 si lleva caja de regalo

#  

# \## C3: Comportamiento común (interfaz)

#  

# \- \*\*Interfaz `Regalable`:\*\*

# &#x20; - `llevaCajaRegalo()`

# &#x20; - `registrarCajaRegalo()`

# \- Solo la implementa la clase `Cupcake`

#  

# \## C4: Entidad relacionada (colaboración entre objetos y relación de uno a muchos)

#  

# \- \*\*Cliente:\*\*

# &#x20; - rut

# &#x20; - nombreCompleto

# &#x20; - telefono

# \- Un cliente puede tener varios productos y cada `Producto` pertenece a un `Cliente`

# \- En la base de datos, el RUT es llave primaria de `Cliente` y llave foránea en `Producto`

#  

# \## C5: Identificador único (validación de formato)

#  

# \- Formato: `PRO` + 4 dígitos

# \- Ejemplos válidos: `PRO0000`, `PRO0001`

