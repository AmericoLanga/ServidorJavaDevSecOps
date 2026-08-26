//package Servidor;
import java.security.MessageDigest;

public class GerenciadorSenha{

    //Transformar qualquer texto em hash 
    public static String gerarHash(String senhaEmTexto){
     
        try{
            //Instancia algoritmo nativo do sha do java
            MessageDigest algoritmo = MessageDigest.getInstance("SHA-256");

            //Transforma a senha em uma sequencia de bytes e aplica a criptografia
            byte[] hashBytes = algoritmo.digest(senhaEmTexto.getBytes("UTF-8"));

            //Transforma os bytes criptografados em formato de texto de hexadecimal
            StringBuilder hexaString = new  StringBuilder();
            for(byte b: hashBytes){
                String hex = String.format("%02X", 0xff & b);
                hexaString.append(hex);
            }
            return hexaString.toString();

        }catch (Exception e){
            throw new RuntimeException("Erro ao gerar criptografia", e);
        }


    }
}

