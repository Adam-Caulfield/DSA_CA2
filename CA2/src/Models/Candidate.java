package Models;

public class Candidate {

    private Politician politician;
    private String partyAtElection;
    private int votes;

    public Candidate(Politician politician, String partyAtElection, int votes) {
        this.politician = politician;
        this.partyAtElection = partyAtElection;
        this.votes = votes;
    }

    public Politician getPolitician() {
        return politician;
    }

    public void setPolitician(Politician politician) {
        this.politician = politician;
    }

    public String getPartyAtElection() {
        return partyAtElection;
    }

    public void setPartyAtElection(String partyAtElection) {
        this.partyAtElection = partyAtElection;
    }

    public int getVotes() {
        return votes;
    }

    public void setVotes(int votes) {
        this.votes = votes;
    }

    @Override
    public String toString() {
        return "Candidate{" +
                "politician=" + politician.getName() +
                ", partyAtElection='" + partyAtElection + '\'' +
                ", votes=" + votes +
                '}';
    }
}
