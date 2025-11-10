package model;

public class Candidate {
    private int id;
    private String name;
    private String party;
    private int votesCount;

    public Candidate(int id, String name, String party) {
        this.id = id;
        this.name = name;
        this.party = party;
        this.votesCount = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getParty() {
        return party;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public int getVotesCount() {
        return votesCount;
    }

    public void setVotesCount(int votesCount) {
        this.votesCount = votesCount;
    }

    public void incrementVotes() {
        this.votesCount++;
    }

    @Override
    public String toString() {
        return "Candidate{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", party='" + party + '\'' +
                ", votesCount=" + votesCount +
                '}';
    }
}
