package pe.edu.vallegrande.democifrado;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

public class Main {
    public static void main(String[] args) {
        try {
            String mensajeOriginal = "Hola profesor Jose Quispe";
            
            // 1. Definir una clave (Para AES-128 deben ser 16 bytes)
            byte[] keyBytes = "ClaveSecreta1234".getBytes();
            SecretKeySpec clave = new SecretKeySpec(keyBytes, "AES");

            // 2. Crear el IV (Initial Vector)
            // En el modo CTR, el IV de 16 bytes se divide típicamente en dos partes:
            // - Un Nonce (Número único) de 12 u 8 bytes.
            // - Un Contador (Counter) de 4 u 8 bytes que se incrementa automáticamente.
            byte[] iv = new byte[16];
            
            // Generamos 12 bytes aleatorios para el Nonce
            SecureRandom random = new SecureRandom();
            byte[] nonce = new byte[12];
            random.nextBytes(nonce);
            
            // Copiamos el Nonce en los primeros 12 bytes del IV
            System.arraycopy(nonce, 0, iv, 0, nonce.length);
            
            // Los últimos 4 bytes son nuestro Contador (Counter) inicial.
            // Java se encargará de incrementarlo bloque por bloque.
            // Lo iniciaremos explícitamente en 1 (00 00 00 01):
            iv[12] = 0;
            iv[13] = 0;
            iv[14] = 0;
            iv[15] = 1; 

            IvParameterSpec ivSpec = new IvParameterSpec(iv);

            // --- PROCESO DE CIFRADO ---
            // Usamos AES en modo CTR sin relleno (NoPadding)
            Cipher cifrador = Cipher.getInstance("AES/CTR/NoPadding");
            cifrador.init(Cipher.ENCRYPT_MODE, clave, ivSpec);
            
            byte[] bytesCifrados = cifrador.doFinal(mensajeOriginal.getBytes());
            String textoBase64 = Base64.getEncoder().encodeToString(bytesCifrados);
            
            System.out.println("Mensaje Cifrado (Base64): " + textoBase64);

            // --- PROCESO DE DESCIFRADO ---
            // ¡Importante! Usamos la MISMA clave y el MISMO IV para volver
            cifrador.init(Cipher.DECRYPT_MODE, clave, ivSpec);
            byte[] bytesDescifrados = cifrador.doFinal(Base64.getDecoder().decode(textoBase64));
            
            System.out.println("Mensaje Descifrado: " + new String(bytesDescifrados));

        } catch (Exception e) {
            System.out.println("Error en el proceso: " + e.getMessage());
        }
    }
}
