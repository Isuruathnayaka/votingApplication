package com.example.voting_system.Controller;

import javafx.application.Platform;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URL;
import java.util.ResourceBundle;

public class ServerController implements Initializable {

    public Label lblvotingCount;
    public ListView<String> username;
    public ListView<String> vote;

    private int voteCount = 0;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        new Thread(() -> {
            try {
                ServerSocket serverSocket = new ServerSocket(1234);
                System.out.println("Server started on port 1234...");

                while (true) { // handle multiple clients
                    Socket socket = serverSocket.accept();
                    DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
                    String receivedData = dataInputStream.readUTF(); // e.g. "Isuru:Option A"

                    Platform.runLater(() -> updateVoteList(receivedData));

                    dataInputStream.close();
                    socket.close();
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void updateVoteList(String data) {
        String[] parts = data.split(":");
        if (parts.length == 2) {
            String user = parts[0];
            String choice = parts[1];

            username.getItems().add(user);
            vote.getItems().add(choice);

            voteCount++;
            lblvotingCount.setText("Total Votes: " + voteCount);
        }
    }
}
