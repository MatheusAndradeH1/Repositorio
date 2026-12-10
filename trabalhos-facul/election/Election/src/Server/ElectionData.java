package Server;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ElectionData {
    private String question;
    private Map<String, Integer> voteCount;
    private List<String> registeredVoters;
    private boolean electionActive;
    private int maxVotes;
    private final PropertyChangeSupport support;

    public ElectionData(String question, List<String> options, int maxVotes){
        registeredVoters = new ArrayList<>();
        this.question = question;
        this.voteCount = new HashMap<>();
        this.electionActive = true;
        this.maxVotes = maxVotes;
        this.support = new PropertyChangeSupport(this);

        for(String option : options){
            voteCount.put(option, 0);
        }
    }

    public synchronized boolean isElectionActive(){
        return electionActive;
    }

    public synchronized void setElectionActive(boolean electionActive){
        boolean oldState = this.electionActive;
        this.electionActive = electionActive;

        support.firePropertyChange("electionActive", oldState, electionActive);
    }

    public int getMaxVotes(){
        return maxVotes;
    }

    public void addPropertyChangeListener(PropertyChangeListener listener){
        support.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener){
        support.removePropertyChangeListener(listener);
    }

    public synchronized boolean recordVote(String cpf, String option) {
        if(isValidVote(cpf, option)) {
            voteCount.put(option, voteCount.get(option) + 1);
            registeredVoters.add(cpf);
            if(hasEnded()){
                endElection();
            }
            return true;
        }
        return false;
    }

    public Map<String, Integer> getResults(){
        return new HashMap<>(voteCount);
    }

    public boolean isValidVote(String cpf, String option){
        return CPFValidator.isValid(cpf, registeredVoters) && voteCount.containsKey(option);
    }

    public String getQuestion(){
        return question;
    }

    public List getOptions(){
        List options = new ArrayList<>();
        voteCount.forEach((k,v)->options.add(k));
        return options;
    }

    public int getTotalVotes(){
        int total = 0;
        for(Integer count : voteCount.values()){
            total += count;
        }
        return total;
    }

    public boolean hasEnded(){
        return (getTotalVotes() == maxVotes);
    }

    public void endElection(){
        electionActive = false;
    }
}
