//package Servidor;
import javax.net.ssl.SSLServerSocket; //versao de segura de serverSocket
import javax.net.ssl.SSLServerSocketFactory; // fabrica
import java.net.Socket;

public class ServidorPOO{
    public static void main(String[] args) {
        int porta = 8082;

        //pedimos a fabrica para prepara o ambiente
        SSLServerSocketFactory sslFactory = (SSLServerSocketFactory) SSLServerSocketFactory.getDefault();

        //estamos ligando o servidor e dando ou abrindo a porta 8082 com seguranca criptografada TLS
        try (SSLServerSocket servidor = (SSLServerSocket) sslFactory.createServerSocket(porta)){//
            System.out.println("Servidor iniciado na porta: " +porta);

            while(true){
                //O loop fica travado aqui a espera de alguem conecta...
                Socket novoCliente = servidor.accept();
                System.out.println("Conexao receciba...");

                //Atendimento, objeto que vai cuidar do clinte
                ClienteHandler atendimento = new ClienteHandler(novoCliente);

                //nova thread na memoria, entregamos o objeto
                Thread threadParalela = new Thread(atendimento);
                threadParalela.start();
                //assim o codigo volta para o proximo esperando o proximo cliente
            }
        }catch (Exception e){
            System.out.println("Erro critico no servidor principal: " + e.getMessage());
        }
    }
}
