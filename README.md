# Veterinaria – Aplicación de consola usando Kotlin

Aplicación simple de consola para gestionar una consulta veterinaria. Permite registrar los datos del tutor, de la mascota y de la consulta, calculando el total a pagar aplicando descuentos según el tipo y estado de la consulta.

## ✨ Características
- Entrada interactiva por consola (sin dependencias externas).
- Validación básica de entradas numéricas para evitar errores al elegir opciones.
- Cálculo de descuentos:
  - Vacuna finalizada: 10% de descuento.
  - Control finalizado: 15% de descuento.
- Resumen claro de la consulta con total a pagar.

## 📐 Estructura del proyecto
```
src
  ├─ Main.kt                 // Punto de entrada. Ejecuta la aplicación
  ├─ Veterinaria.kt          // Flujo de interacción con el usuario
  └─ model/
     ├─ Mascota.kt           // Datos de la mascota
     ├─ Tutor.kt             // Datos del tutor
     └─ Consulta.kt          // Lógica de cálculo y resumen de la consulta

```

## 🛠️ Tecnologías utilizadas
- JDK 17+
- Kotlin 1.9+
- IntelliJ IDEA

## ⚙️ Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Asegurarse de que el SDK del proyecto esté configurado.
3. Abrir `src/Main.kt` y ejecutar la función `main`.


## ✏️ Flujo de uso
1. El sistema solicita los datos del tutor: nombre, teléfono y correo. Si algún campo se deja vacío, se asignan valores por defecto (por ejemplo, "Tutor desconocido").
2. Solicita el nombre y la especie de la mascota.
3. Solicita el tipo de consulta: [1] Vacuna, [2] Control, [3] Otro. Valida que sea 1–3.
4. Solicita el estado de la consulta: [1] Incompleto, [2] Finalizado. Valida que sea 1–2.
5. Calcula el valor base según el tipo de consulta:
   - Vacuna → 15000
   - Control → 10000
   - Otro → 10000
6. Aplica descuentos si corresponde y muestra el resumen con el total.
