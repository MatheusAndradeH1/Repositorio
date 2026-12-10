package Client;

import Connection.ConnectionHandler;

import javax.swing.*;
import java.io.IOException;
import java.util.List;

public class VotingClient extends ConnectionHandler {
    private boolean electionActive;
    private String question;
    private List<String> options;

    public VotingClient(int port) throws IOException{
        super("localhost", port);
        try {
            electionActive = (boolean) receive();
            question = (String) receive();
            options = (List) receive();
        } catch (IOException | ClassNotFoundException e){
            System.out.println("Erro ao conectar-se ao servidor.");
        }
    }

    public String getQuestion(){
        return question;
    }

    public List getOptions(){
        return options;
    }

    public void sendVote(String cpf, String vote) throws IOException{
        try{
            if(electionActive){
                send(cpf);
                send(vote);

                String response = (String) receive();
                JOptionPane.showMessageDialog(null, response);
            }else{
                System.out.println("Votação encerrada.");
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao enviar o voto ao servidor.");
        } finally {
            close();
        }
    }

    public void receiveElectionState() throws IOException, ClassNotFoundException {
        electionActive = (boolean) receive();
    }

    public boolean isElectionActive(){
        return electionActive;
    }
}
