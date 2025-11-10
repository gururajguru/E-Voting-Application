package main;

import service.ElectionManager;
import ui.LoginUI;

public class EVotingApp {
    public static void main(String[] args) {
        ElectionManager electionManager = new ElectionManager();
        
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginUI(electionManager);
        });
    }
}
