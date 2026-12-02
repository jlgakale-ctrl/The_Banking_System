package views;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.List;

public class TransactionView extends VBox {

    private ComboBox<String> accountBox;
    private Label balanceLabel;
    private TextField amountField;
    private ListView<String> historyList;
    private Label message;

    public TransactionView(Runnable depositAction, Runnable withdrawAction,
                           Runnable interestAction, Runnable backAction) {

        setSpacing(10);
        setPadding(new Insets(30));
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #f1f5f9;");

        Label title = new Label("TRANSACTIONS");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #123b68;");

        accountBox = new ComboBox<>();
        accountBox.setPromptText("Select account");
        accountBox.setMaxWidth(300);

        balanceLabel = new Label("Balance: -");
        balanceLabel.setStyle("-fx-font-weight: bold;");

        amountField = new TextField();
        amountField.setPromptText("Amount (BWP)");
        amountField.setMaxWidth(300);

        Button depositButton = new Button("DEPOSIT");
        depositButton.setStyle("-fx-background-color: #123b68; -fx-text-fill: white;");
        depositButton.setOnAction(e -> {
            depositAction.run();
        });

        Button withdrawButton = new Button("WITHDRAW");
        withdrawButton.setOnAction(e -> {
            withdrawAction.run();
        });

        Button interestButton = new Button("PAY INTEREST");
        interestButton.setOnAction(e -> {
            interestAction.run();
        });

        HBox buttonRow = new HBox(10);
        buttonRow.setAlignment(Pos.CENTER);
        buttonRow.getChildren().addAll(depositButton, withdrawButton, interestButton);

        message = new Label();

        Label historyLabel = new Label("Transaction history");
        historyLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #123b68;");

        historyList = new ListView<>();
        historyList.setMaxWidth(450);
        historyList.setPrefHeight(200);

        Button backButton = new Button("BACK TO ACCOUNTS");
        backButton.setOnAction(e -> {
            backAction.run();
        });

        getChildren().addAll(
            title,
            accountBox,
            balanceLabel,
            amountField,
            buttonRow,
            message,
            historyLabel,
            historyList,
            backButton
        );
    }

    // methods the controller uses to put data in the screen

    public void setAccounts(List<String> accountNumbers) {
        accountBox.setItems(FXCollections.observableArrayList(accountNumbers));
    }

    // choosing an account here also runs the "account changed" action
    public void setSelectedAccount(String accountNumber) {
        accountBox.setValue(accountNumber);
    }

    public void setBalance(String balance) {
        balanceLabel.setText("Balance: " + balance);
    }

    // each item looks like: 2026-11-20 | Deposit | 250.00 | 5500.00
    public void setHistory(List<String> lines) {
        historyList.setItems(FXCollections.observableArrayList(lines));
    }

    public void setMessage(String text) {
        message.setText(text);
    }

    public void clearAmount() {
        amountField.clear();
    }

    // the controller uses this to reload the history when the account changes
    public void setOnAccountChanged(Runnable action) {
        accountBox.setOnAction(e -> {
            action.run();
        });
    }

    // methods the controller uses to get what the user typed

    public String getSelectedAccount() {
        return accountBox.getValue();
    }

    public String getAmount() {
        return amountField.getText();
    }
}