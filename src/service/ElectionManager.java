package service;

import model.Candidate;
import model.Voter;
import java.util.ArrayList;
import java.util.List;

public class ElectionManager {
    private List<Candidate> candidates;
    private List<Voter> voters;
    private static int candidateIdCounter = 1;
    private static int voterIdCounter = 1;

    public ElectionManager() {
        this.candidates = new ArrayList<>();
        this.voters = new ArrayList<>();
        initializeDefaultVoters();
    }

    private void initializeDefaultVoters() {
        voters.add(new Voter(voterIdCounter++, "voter1", "pass123"));
        voters.add(new Voter(voterIdCounter++, "voter2", "pass456"));
        voters.add(new Voter(voterIdCounter++, "voter3", "pass789"));
    }

    public boolean addCandidate(String name, String party) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        for (Candidate candidate : candidates) {
            if (candidate.getName().equalsIgnoreCase(name)) {
                return false;
            }
        }

        candidates.add(new Candidate(candidateIdCounter++, name, party));
        return true;
    }

    public List<Candidate> getAllCandidates() {
        return new ArrayList<>(candidates);
    }

    public boolean addVoter(String voterName, String password) {
        if (voterName == null || voterName.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            return false;
        }

        for (Voter voter : voters) {
            if (voter.getVoterName().equalsIgnoreCase(voterName)) {
                return false;
            }
        }

        voters.add(new Voter(voterIdCounter++, voterName, password));
        return true;
    }

    public Voter authenticateVoter(String voterName, String password) {
        if (voterName == null || voterName.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            return null;
        }

        for (Voter voter : voters) {
            if (voter.getVoterName().equals(voterName) && 
                voter.getPassword().equals(password)) {
                return voter;
            }
        }
        return null;
    }

    public boolean castVote(Voter voter, Candidate candidate) {
        if (voter == null || candidate == null) {
            return false;
        }

        if (voter.isHasVoted()) {
            return false;
        }

        candidate.incrementVotes();
        voter.setHasVoted(true);
        return true;
    }

    public List<Candidate> getResults() {
        return new ArrayList<>(candidates);
    }

    public Candidate getCandidateById(int id) {
        for (Candidate candidate : candidates) {
            if (candidate.getId() == id) {
                return candidate;
            }
        }
        return null;
    }

    public int getTotalVotes() {
        int total = 0;
        for (Candidate candidate : candidates) {
            total += candidate.getVotesCount();
        }
        return total;
    }

    public int getTotalVoters() {
        return voters.size();
    }

    public List<Voter> getAllVoters() {
        return new ArrayList<>(voters);
    }
}
