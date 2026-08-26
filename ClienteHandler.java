//package Servidor;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

//Runnable diz ao java que esse classw pode rodar em uma thrad paralela
public class ClienteHandler implements Runnable {

    //Atributos
    private Socket socketCliente;
    private final String hash256Correto = "227AD47F7C161DD0CD8896B4540CD75E9E292E07DF4BEAF02B6634CFB8892ABC"; 
    
    //Construtor O servidor passa o socket do cliete recem chegado par ca
    public ClienteHandler(Socket socket){
        this.socketCliente = socket;
    }

       @Override
    public void run() {
       //tudo que acontece aqui roda em paralelo com os putros clientes
       try(
        BufferedReader entrada = new BufferedReader(new InputStreamReader(socketCliente.getInputStream()));

        PrintWriter saida = new PrintWriter(socketCliente.getOutputStream(), true)
    )
       {
            saida.println("Servidor Seguro Conectado");
            saida.println("Digite a sua senha de Acesso:");
            String senhaDigitada = entrada.readLine();

            //nossa classe de criptograia
            String hasDigitado = GerenciadorSenha.gerarHash(senhaDigitada);

            //ip do cliente
             String ipCliente = socketCliente.getInetAddress().getHostAddress();

            //Comparamos os hashs armazenado e o hash transformmado atraves da senha digitada pelo usuario
            if(hash256Correto.equals(hasDigitado)){
                saida.println("Autenticado com Sucesso! Acesso permitido ao Sistema Leit.");
                //Mostrando o ip da maquina e a porta que foi aberta
                System.out.println("Log: Sucesso de Login vindo de: " +ipCliente);
            }else{
                saida.println("Acesso Negado! senha incorreta.");
                System.out.println("LOG: Tentativa falhada de login vindo de IP: " +ipCliente);
            }


        }catch (Exception e){
            System.out.println("Erro no canal do cliente: " + e.getMessage());
        } // o socket fecha automaticamente aqui ao terminar o atendimento
     }
}

