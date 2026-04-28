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

            
            byte[] keyBytes = "ClaveSecreta1234".getBytes();
            SecretKeySpec clave = new SecretKeySpec(keyBytes, "AES");


            byte[] iv = new byte[16];
            SecureRandom random = new SecureRandom();
            byte[] nonce = new byte[12];
            random.nextBytes(nonce);
            System.arraycopy(nonce, 0, iv, 0, nonce.length);
            iv[12] = 0;
            iv[13] = 0;
            iv[14] = 0;
            iv[15] = 1; 

            IvParameterSpec ivSpec = new IvParameterSpec(iv);

            // --- PROCESO DE CIFRADO ---
            Cipher cifrador = Cipher.getInstance("AES/CTR/NoPadding");
            cifrador.init(Cipher.ENCRYPT_MODE, clave, ivSpec);
            
            byte[] bytesCifrados = cifrador.doFinal(mensajeOriginal.getBytes());
            String textoBase64 = Base64.getEncoder().encodeToString(bytesCifrados);
            
            System.out.println("Mensaje Cifrado (Base64): " + textoBase64);

            // --- PROCESO DE DESCIFRADO ---
            cifrador.init(Cipher.DECRYPT_MODE, clave, ivSpec);
            byte[] bytesDescifrados = cifrador.doFinal(Base64.getDecoder().decode(textoBase64));
            
            System.out.println("Mensaje Descifrado: " + new String(bytesDescifrados));

        } catch (Exception e) {
            System.out.println("Error en el proceso: " + e.getMessage());
        }
    }
}
