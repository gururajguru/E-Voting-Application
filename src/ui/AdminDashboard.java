package ui;

import service.ElectionManager;
import model.Candidate;
import model.Voter;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class AdminDashboard extends JFrame {
    private ElectionManager electionManager;
    private JTable candidatesTable;
    private JTable resultsTable;
    private JTable votersTable;
    private DefaultTableModel candidatesTableModel;
    private DefaultTableModel resultsTableModel;
    private DefaultTableModel votersTableModel;
    private JTextField candidateNameField;
    private JTextField partyNameField;
    private JTextField voterNameField;
    private JPasswordField voterPasswordField;

    public AdminDashboard(ElectionManager electionManager) {
        this.electionManager = electionManager;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("E-Voting Application - Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(25, 118, 210));
        JLabel titleLabel = new JLabel("Admin Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.PLAIN, 14));
        tabbedPane.setBackground(new Color(25, 118, 210));

        tabbedPane.addTab("Add Candidate", createAddCandidatePanel());
        tabbedPane.addTab("View Candidates", createViewCandidatesPanel());
        tabbedPane.addTab("View Results", createViewResultsPanel());
        tabbedPane.addTab("Add Voter", createAddVoterPanel());
        tabbedPane.addTab("View Voters", createViewVotersPanel());

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(240, 248, 255));
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        JLabel statsLabel = new JLabel("Total Candidates: " + electionManager.getAllCandidates().size() + " | Total Voters: " + electionManager.getTotalVoters());
        statsLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        
        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        logoutButton.setBackground(new Color(200, 0, 0));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setPreferredSize(new Dimension(120, 40));
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginUI(electionManager);
        });
        bottomPanel.add(statsLabel);
        bottomPanel.add(logoutButton);

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private JPanel createAddCandidatePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel candidateNameLabel = new JLabel("Candidate Name:");
        candidateNameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        panel.add(candidateNameLabel, gbc);

        candidateNameField = new JTextField(25);
        candidateNameField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.7;
        panel.add(candidateNameField, gbc);

        JLabel partyNameLabel = new JLabel("Party Name:");
        partyNameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        panel.add(partyNameLabel, gbc);

        partyNameField = new JTextField(25);
        partyNameField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.7;
        panel.add(partyNameField, gbc);

        JButton addButton = new JButton("Add Candidate");
        addButton.setFont(new Font("Arial", Font.BOLD, 14));
        addButton.setBackground(new Color(25, 118, 210));
        addButton.setForeground(Color.WHITE);
        addButton.setPreferredSize(new Dimension(150, 40));
        addButton.addActionListener(new AddCandidateListener());
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(30, 15, 15, 15);
        panel.add(addButton, gbc);

        gbc.gridy = 3;
        gbc.weighty = 1.0;
        panel.add(new JLabel(""), gbc);

        return panel;
    }

    private JPanel createViewCandidatesPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));

        candidatesTableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Party", "Votes"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        candidatesTable = new JTable(candidatesTableModel);
        candidatesTable.setFont(new Font("Arial", Font.PLAIN, 12));
        candidatesTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        candidatesTable.setRowHeight(25);
        candidatesTable.setSelectionBackground(new Color(25, 118, 210));

        JScrollPane scrollPane = new JScrollPane(candidatesTable);
        scrollPane.setBackground(new Color(240, 248, 255));

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        refreshButton.setBackground(new Color(25, 118, 210));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setPreferredSize(new Dimension(120, 40));
        refreshButton.addActionListener(e -> loadCandidatesTable());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.add(refreshButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        loadCandidatesTable();
        return panel;
    }

    private JPanel createViewResultsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));

        resultsTableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Party", "Total Votes"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        resultsTable = new JTable(resultsTableModel);
        resultsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        resultsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        resultsTable.setRowHeight(25);
        resultsTable.setSelectionBackground(new Color(25, 118, 210));

        JScrollPane scrollPane = new JScrollPane(resultsTable);
        scrollPane.setBackground(new Color(240, 248, 255));

        JButton refreshButton = new JButton("Refresh Results");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        refreshButton.setBackground(new Color(25, 118, 210));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setPreferredSize(new Dimension(150, 40));
        refreshButton.addActionListener(e -> loadResultsTable());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.add(refreshButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        loadResultsTable();
        return panel;
    }

    private void loadCandidatesTable() {
        candidatesTableModel.setRowCount(0);
        List<Candidate> candidates = electionManager.getAllCandidates();
        for (Candidate candidate : candidates) {
            candidatesTableModel.addRow(new Object[]{
                candidate.getId(),
                candidate.getName(),
                candidate.getParty(),
                candidate.getVotesCount()
            });
        }
    }

    private void loadResultsTable() {
        resultsTableModel.setRowCount(0);
        List<Candidate> results = electionManager.getResults();
        for (Candidate candidate : results) {
            resultsTableModel.addRow(new Object[]{
                candidate.getId(),
                candidate.getName(),
                candidate.getParty(),
                candidate.getVotesCount()
            });
        }
    }

    private JPanel createAddVoterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel voterNameLabel = new JLabel("Voter Username:");
        voterNameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        panel.add(voterNameLabel, gbc);

        voterNameField = new JTextField(25);
        voterNameField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.7;
        panel.add(voterNameField, gbc);

        JLabel voterPasswordLabel = new JLabel("Voter Password:");
        voterPasswordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        panel.add(voterPasswordLabel, gbc);

        voterPasswordField = new JPasswordField(25);
        voterPasswordField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.7;
        panel.add(voterPasswordField, gbc);

        JButton addVoterButton = new JButton("Register Voter");
        addVoterButton.setFont(new Font("Arial", Font.BOLD, 14));
        addVoterButton.setBackground(new Color(0, 150, 0));
        addVoterButton.setForeground(Color.WHITE);
        addVoterButton.setPreferredSize(new Dimension(150, 40));
        addVoterButton.addActionListener(new AddVoterListener());
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(30, 15, 15, 15);
        panel.add(addVoterButton, gbc);

        gbc.gridy = 3;
        gbc.weighty = 1.0;
        panel.add(new JLabel(""), gbc);

        return panel;
    }

    private JPanel createViewVotersPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));

        votersTableModel = new DefaultTableModel(
            new String[]{"ID", "Username", "Has Voted"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        votersTable = new JTable(votersTableModel);
        votersTable.setFont(new Font("Arial", Font.PLAIN, 12));
        votersTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        votersTable.setRowHeight(25);
        votersTable.setSelectionBackground(new Color(25, 118, 210));

        JScrollPane scrollPane = new JScrollPane(votersTable);
        scrollPane.setBackground(new Color(240, 248, 255));

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        refreshButton.setBackground(new Color(25, 118, 210));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setPreferredSize(new Dimension(120, 40));
        refreshButton.addActionListener(e -> loadVotersTable());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.add(refreshButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        loadVotersTable();
        return panel;
    }

    private void loadVotersTable() {
        votersTableModel.setRowCount(0);
        List<Voter> voters = electionManager.getAllVoters();
        for (Voter voter : voters) {
            votersTableModel.addRow(new Object[]{
                voter.getId(),
                voter.getVoterName(),
                voter.isHasVoted() ? "Yes" : "No"
            });
        }
    }

    private class AddCandidateListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String candidateName = candidateNameField.getText().trim();
            String partyName = partyNameField.getText().trim();

            if (candidateName.isEmpty() || partyName.isEmpty()) {
                JOptionPane.showMessageDialog(AdminDashboard.this,
                    "Candidate name and party name cannot be empty!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (electionManager.addCandidate(candidateName, partyName)) {
                JOptionPane.showMessageDialog(AdminDashboard.this,
                    "Candidate added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                candidateNameField.setText("");
                partyNameField.setText("");
                loadCandidatesTable();
                loadResultsTable();
            } else {
                JOptionPane.showMessageDialog(AdminDashboard.this,
                    "Candidate already exists or invalid input!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private class AddVoterListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String voterName = voterNameField.getText().trim();
            String voterPassword = new String(voterPasswordField.getPassword()).trim();

            if (voterName.isEmpty() || voterPassword.isEmpty()) {
                JOptionPane.showMessageDialog(AdminDashboard.this,
                    "Voter username and password cannot be empty!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (electionManager.addVoter(voterName, voterPassword)) {
                JOptionPane.showMessageDialog(AdminDashboard.this,
                    "Voter registered successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                voterNameField.setText("");
                voterPasswordField.setText("");
                loadVotersTable();
            } else {
                JOptionPane.showMessageDialog(AdminDashboard.this,
                    "Voter already exists or invalid input!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
