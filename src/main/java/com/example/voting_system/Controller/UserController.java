package com.example.voting_system.Controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.URL;
import java.util.ResourceBundle;

public class UserController implements Initializable {
    public TextField txtUsername;
    public RadioButton optionA;
    public RadioButton optionB;
    public RadioButton optionC;

    private ToggleGroup voteGroup;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        voteGroup = new ToggleGroup();
        optionA.setToggleGroup(voteGroup);
        optionB.setToggleGroup(voteGroup);
        optionC.setToggleGroup(voteGroup);
    }

    public void btnVote(ActionEvent actionEvent) {
        String username = txtUsername.getText();
        RadioButton selectedOption = (RadioButton) voteGroup.getSelectedToggle();

        if (username.isEmpty() || selectedOption == null) {
            System.out.println("Please enter username and select an option!");
            return;
        }

        String vote = selectedOption.getText();

        try {
            Socket socket = new Socket("localhost", 1234);
            DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
            dataOutputStream.writeUTF(username + ":" + vote);
            dataOutputStream.flush();
            dataOutputStream.close();
            socket.close();

            System.out.println("Vote sent: " + username + " -> " + vote);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void btnAddUser(ActionEvent actionEvent) {
        new Thread(()->{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/voting_system/Users.fxml"));
            try {
                Scene scene=new Scene(fxmlLoader.load());
                Platform.runLater(()->{
                    Stage stage=new Stage();
                    stage.setScene(scene);
                    stage.setTitle("Users");
                    stage.show();
                });

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }
}
