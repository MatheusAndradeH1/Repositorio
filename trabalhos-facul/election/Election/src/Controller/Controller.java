package Controller;

import Client.VotingClient;
import Server.VotingServer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.IOException;
import java.net.ConnectException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Controller {
    private static VotingServer server;
    private static VotingClient client;
    private static JFrame serverWindow;
    private static JTable voteCountTable;
    private static JProgressBar voteCountProgressBar;

    public static void setServer(int port){
        try {
            server = new VotingServer(55555);
        } catch (ConnectException e){
            JOptionPane.showMessageDialog(null, "Falha ao conectar-se ao servidor.");
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void setServerElectionData(String question, List<String> options, int maxVotes){
        server.setElectionData(question, options, maxVotes);
    }

    public static void startServer(){
        server.start();
    }

    public static String getQuestionServer(){
        return server.getElectionData().getQuestion();
    }

    public static Map<String, Integer> getResultsServer(){
        return server.getElectionData().getResults();
    }

    public static void setServerWindow(JFrame frame){
        serverWindow = frame;
    }

    public static void setVoteCountTable(JTable table){
        voteCountTable = table;
    }

    public static void setProgressBar(JProgressBar progressBar){
        voteCountProgressBar = progressBar;
        voteCountProgressBar.setMaximum(server.getElectionData().getMaxVotes());
    }

    public static void updateVoteCountTable(){
        DefaultTableModel model = new DefaultTableModel(){
            public boolean isCellEditable(int row, int cow){
                return false;
            }
        };
        model.addColumn("Opção");
        model.addColumn("Voto");

        Controller.getResultsServer().forEach((k,v)->{
            model.addRow(new Object[]{k, v});
        });

        voteCountTable.setModel(model);
    }

    public static void updateVoteCountProgressBar(){
        voteCountProgressBar.setValue(voteCountProgressBar.getValue() + 1);
    }

    public static void updateVoteCount(){
        updateVoteCountTable();
        updateVoteCountProgressBar();
    }

    public static void endElection(){
        JOptionPane.showMessageDialog(serverWindow, "Votação Encerrada. Opção vencedora: " +
                Collections.max(getResultsServer().entrySet(), Map.Entry.comparingByValue()).getKey());
        serverWindow.dispose();
    }

    public static void setClient(int port){
        try {
            client = new VotingClient(port);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getQuestionClient(){
        return client.getQuestion();
    }

    public static List getOptionsClient(){
        return client.getOptions();
    }

    public static void receiveElectionState() throws IOException, ClassNotFoundException {
        client.receiveElectionState();
    }

    public static void sendVote(String cpf, String option){
        try {
            client.sendVote(cpf, option);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}