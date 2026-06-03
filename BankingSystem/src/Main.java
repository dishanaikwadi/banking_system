import java.util.Scanner;

import model.Account;
import service.AccountService;
import service.LoginService;
import ui.LoginFrame;

public class Main {

    public static void main(String[] args) {

        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginFrame();
        });
    }
}