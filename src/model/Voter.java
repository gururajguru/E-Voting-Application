package model;

public class Voter {
    private int id;
    private String voterName;
    private String password;
    private boolean hasVoted;

    public Voter(int id, String voterName, String password) {
        this.id = id;
        this.voterName = voterName;
        this.password = password;
        this.hasVoted = false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getVoterName() {
        return voterName;
    }

    public void setVoterName(String voterName) {
        this.voterName = voterName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isHasVoted() {
        return hasVoted;
    }

    public void setHasVoted(boolean hasVoted) {
        this.hasVoted = hasVoted;
    }

    @Override
    public String toString() {
        return "Voter{" +
                "id=" + id +
                ", voterName='" + voterName + '\'' +
                ", hasVoted=" + hasVoted +
                '}';
    }
}
