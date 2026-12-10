package Server;

import Connection.ConnectionHandler;
import Controller.Controller;

import javax.naming.ldap.Control;
import java.io.IOException;
import java.net.Socket;

public class ClientHandler extends ConnectionHandler {
    private ElectionData electionData;

    public ClientHandler(Socket clientSocket, ElectionData electionData) throws IOException{
        super(clientSocket);
        this.electionData = electionData;
        send(electionData.isElectionActive());
        send(electionData.getQuestion());
        send(electionData.getOptions());
    }

    public void run(){
        try{
            while(!electionData.hasEnded()){
                System.out.println("ClientHandler rodando...");

                send(electionData.isElectionActive());
                if(electionData.isElectionActive()) {
                    String cpf = (String) receive();
                    String vote = (String) receive();

                    boolean isSent = electionData.recordVote(cpf, vote);
                    if(isSent){
                        send("Voto computado.");
                        Controller.updateVoteCount();
                    }else{
                        send("Voto inválido ou CPF duplicado.");
                    }
                }
            }

            close();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
