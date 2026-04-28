# Demo de Cifrado Simétrico en Java (AES/CTR/NoPadding)

Este proyecto demuestra el proceso de **cifrado y descifrado simétrico** utilizando exclusivamente las librerías estándar de Java (`javax.crypto.Cipher`), cumpliendo con la restricción de **no usar librerías externas** (como JOSE, BouncyCastle, etc.).

## 📌 Requisitos Cubiertos
- ✔️ Cifrado y descifrado simétrico.
- ✔️ Uso del módulo `Cipher` nativo de Java.
- ✔️ Algoritmo AES.
- ✔️ Código funcional (0 dependencias de terceros).
- ✔️ Explicación clara de las configuraciones y términos técnicos.

---

## 🧠 Términos y Conceptos Clave (Para sustentación)

Para obtener el puntaje completo, es fundamental entender los términos y las configuraciones utilizadas en el código:

### 1. Cifrado Simétrico
Significa que **la misma clave** se utiliza tanto para **cifrar** como para **descifrar** la información. Si alguien tiene la clave, puede leer el mensaje original. En nuestro código, esto se evidencia al usar la misma variable `clave` en ambos procesos (`ENCRYPT_MODE` y `DECRYPT_MODE`).

### 2. Algoritmo AES (Advanced Encryption Standard)
Es un algoritmo de cifrado por bloques ampliamente utilizado y estandarizado. En este proyecto utilizamos una clave de **128 bits** (que equivalen a 16 bytes: `"ClaveSecreta1234"`). 

### 3. Modo CTR (Counter Mode)
AES normalmente cifra por bloques (de 16 bytes a la vez). El modo CTR transforma este cifrador de bloques en un **cifrador de flujo**.
- En lugar de cifrar directamente el texto, CTR cifra un "contador" que se va incrementando.
- El resultado de cifrar ese contador se combina con el texto original usando la operación lógica XOR.
- **Ventaja**: Es muy rápido, paralelizable y no requiere que el mensaje tenga un tamaño exacto múltiplo de 16.

### 4. NoPadding (Sin Relleno)
Dado que el modo CTR convierte a AES en un cifrador de flujo (cifra byte por byte mediante XOR), **no es necesario agregar bytes de relleno** al final del mensaje. Por eso usamos la configuración `AES/CTR/NoPadding`.

### 5. IV (Vector de Inicialización)
En el modo CTR, el IV (de 16 bytes para AES) es vital y debe ser único para cada mensaje cifrado con la misma clave. El IV en CTR se divide conceptualmente en dos partes (tal como se ve en el código `Main.java`):

- **Nonce (Number used once):** Una porción de bytes generada aleatoriamente de forma segura (`SecureRandom`). Sirve para asegurar que la secuencia cifrada nunca se repita, incluso si el mensaje y la clave son los mismos. En nuestro código usamos 12 bytes.
- **Counter (Contador):** La porción final del IV (4 bytes en nuestro código). Se inicializa en un número (por ejemplo, 1) y **se incrementa automáticamente por cada bloque de 16 bytes** que se procesa. Java hace este incremento de manera interna por nosotros durante el `doFinal`.

---

## ⚙️ Análisis de la Configuración en `Main.java`

1. **`Cipher.getInstance("AES/CTR/NoPadding");`**
   - `AES`: El algoritmo base.
   - `CTR`: El modo de operación (Counter).
   - `NoPadding`: Sin relleno, porque en CTR no se requiere redondear el tamaño del texto.

2. **`SecretKeySpec clave = new SecretKeySpec(keyBytes, "AES");`**
   - Transforma nuestra clave de 16 bytes en un formato que Java pueda utilizar para el cifrado AES.

3. **`new IvParameterSpec(iv);`**
   - Le pasamos el Vector de Inicialización (Nonce + Contador) configurado al `Cipher`. En el descifrado es **obligatorio** usar el mismo IV que se usó al cifrar.

4. **`cifrador.init(...)` y `cifrador.doFinal(...)`**
   - `init()`: Prepara la herramienta (Cipher) diciéndole si vamos a cifrar o descifrar, qué clave usar y cuál es el IV.
   - `doFinal()`: Ejecuta el proceso matemático de transformación.

---

## 🚀 Cómo ejecutar el proyecto

Puedes ejecutar el archivo `Main.java` directamente usando tu entorno de desarrollo o a través de la consola:

```bash
# Compilar y ejecutar usando java puro (si estás en el directorio raíz)
java src/main/java/pe/edu/vallegrande/democifrado/Main.java
```

**Salida esperada:**
Verás un texto cifrado convertido en Base64 (para que sea legible por pantalla, ya que el cifrado genera bytes no imprimibles) y luego el mismo texto descifrado con éxito.
