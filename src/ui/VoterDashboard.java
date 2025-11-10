package ui;

import service.ElectionManager;
import model.Voter;
import model.Candidate;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class VoterDashboard extends JFrame {
    private ElectionManager electionManager;
    private Voter currentVoter;
    private JTable candidatesTable;
    private DefaultTableModel tableModel;
    private JButton castVoteButton;
    private int selectedCandidateId = -1;

    public VoterDashboard(ElectionManager electionManager, Voter voter) {
        this.electionManager = electionManager;
        this.currentVoter = voter;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("E-Voting Application - Voter Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(25, 118, 210));
        JLabel titleLabel = new JLabel("Voter Dashboard - Welcome, " + currentVoter.getVoterName());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);

        JPanel instructionPanel = new JPanel();
        instructionPanel.setBackground(new Color(200, 220, 255));
        JLabel instructionLabel = new JLabel("Select a candidate and click 'Cast Vote' to vote");
        instructionLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        instructionPanel.add(instructionLabel);

        tableModel = new DefaultTableModel(
            new String[]{"ID", "Candidate Name", "Party"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        candidatesTable = new JTable(tableModel);
        candidatesTable.setFont(new Font("Arial", Font.PLAIN, 13));
        candidatesTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        candidatesTable.setRowHeight(30);
        candidatesTable.setSelectionBackground(new Color(25, 118, 210));
        candidatesTable.setSelectionForeground(Color.WHITE);
        candidatesTable.getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = candidatesTable.getSelectedRow();
            if (selectedRow != -1) {
                selectedCandidateId = (int) tableModel.getValueAt(selectedRow, 0);
            }
        });

        JScrollPane scrollPane = new JScrollPane(candidatesTable);
        scrollPane.setBackground(new Color(240, 248, 255));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));

        castVoteButton = new JButton("Cast Vote");
        castVoteButton.setFont(new Font("Arial", Font.BOLD, 14));
        castVoteButton.setBackground(new Color(0, 150, 0));
        castVoteButton.setForeground(Color.WHITE);
        castVoteButton.setPreferredSize(new Dimension(140, 45));
        castVoteButton.addActionListener(new CastVoteListener());

        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        logoutButton.setBackground(new Color(200, 0, 0));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setPreferredSize(new Dimension(140, 45));
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginUI(electionManager);
        });

        buttonPanel.add(castVoteButton);
        buttonPanel.add(logoutButton);

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(instructionPanel, BorderLayout.BEFORE_FIRST_LINE);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        loadCandidatesTable();
        setVisible(true);
    }

    private void loadCandidatesTable() {
        tableModel.setRowCount(0);
        List<Candidate> candidates = electionManager.getAllCandidates();
        for (Candidate candidate : candidates) {
            tableModel.addRow(new Object[]{
                candidate.getId(),
                candidate.getName(),
                candidate.getParty()
            });
        }
    }

    private class CastVoteListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (selectedCandidateId == -1) {
                JOptionPane.showMessageDialog(VoterDashboard.this,
                    "Please select a candidate first!",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            Candidate selectedCandidate = electionManager.getCandidateById(selectedCandidateId);
            if (selectedCandidate == null) {
                JOptionPane.showMessageDialog(VoterDashboard.this,
                    "Invalid candidate selection!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(VoterDashboard.this,
                "Are you sure you want to vote for " + selectedCandidate.getName() + "?",
                "Confirm Vote",
                JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                if (electionManager.castVote(currentVoter, selectedCandidate)) {
                    JOptionPane.showMessageDialog(VoterDashboard.this,
                        "Vote cast successfully for " + selectedCandidate.getName() + "!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                    castVoteButton.setEnabled(false);
                    candidatesTable.setEnabled(false);
                    JOptionPane.showMessageDialog(VoterDashboard.this,
                        "You will be logged out now.",
                        "Logout",
                        JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                    new LoginUI(electionManager);
                } else {
                    JOptionPane.showMessageDialog(VoterDashboard.this,
                        "You have already voted!",
                        "Voting Restriction",
                        JOptionPane.WARNING_MESSAGE);
                }
            }
        }
    }
}
