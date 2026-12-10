package Server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.List;
import Controller.Controller;

public class VotingServer {
    private ServerSocket serverSocket;
    private ElectionData electionData = null;
    private Thread serverThread;

    public VotingServer(int port) throws IOException{
        serverSocket = new ServerSocket(port);
        serverSocket.setSoTimeout(5000);
    }

    public void setElectionData(String question, List<String> options, int maxVotes){
        if(!question.isBlank() && !options.isEmpty()){
            electionData = new ElectionData(question, options, maxVotes);
        }
    }

    public ElectionData getElectionData(){
        return electionData;
    }

    public void close() throws IOException{
        serverSocket.close();
    }

    private void endElection(){
        try{
            serverThread.interrupt();
            serverSocket.close();
        } catch (IOException e) {
            System.out.println("Erro ao fechar o servidor.");
        }
    }

    public void start(){
        if(electionData != null){
            Thread monitorThread = new Thread(() -> {
                electionData.addPropertyChangeListener(evt -> {
                    if ("electionActive".equals(evt.getPropertyName()) && !(boolean) evt.getNewValue()) {
                        endElection();
                    }
                });
            });
            monitorThread.start();
            serverThread = new Thread(()->{
                while(!electionData.hasEnded()){
                    try{
                        Socket clientSocket = serverSocket.accept();
                        ClientHandler ch = new ClientHandler(clientSocket, electionData);
                        Thread clientHandlerThread = new Thread(ch::run);
                        clientHandlerThread.start();
                    } catch (SocketTimeoutException e){
                        if(electionData.hasEnded()){
                            Controller.endElection();
                        }
                    }catch (IOException e) {
                        System.out.println(e.getMessage());
                        break;
                    }
                }
            });
            serverThread.start();
        }
    }
}
