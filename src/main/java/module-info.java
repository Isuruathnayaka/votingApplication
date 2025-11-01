module com.example.voting_system {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;

    // For your main app package
    opens com.example.voting_system to javafx.fxml;

    // For controllers and the Application class
    opens com.example.voting_system.Controller to javafx.fxml, javafx.graphics;

    exports com.example.voting_system;
    exports com.example.voting_system.Controller;
}
