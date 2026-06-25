package org.adriano;

import org.adriano.database.DatabaseSetup;
import org.adriano.gui.LoginFrameFX;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        DatabaseSetup.createTables();
        System.out.println();

        System.out.println("  Ussername: admin");
        System.out.println("  Password: admin123");
        System.out.println();
        
        launch(args);
    }
    
    @Override
    public void start(Stage primaryStage) {
        LoginFrameFX loginFrame = new LoginFrameFX();
        loginFrame.show();
    }
}