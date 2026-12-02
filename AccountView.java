package views;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.util.List;

public class AccountView extends VBox {

    private Label welcomeLabel;
    private ListView<String> accountList;
    private ComboBox<String> accountTypeBox;
    private TextField branchField;
    private TextField initialDepositField;
    private TextField companyField;
    private TextField companyAddressField;
    private Label message;

    public AccountView(Runnable viewAction, Runnable openAccountAction, Runnable logoutAction) {

        setSpacing(10);
        setPadding(new Insets(30));
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #f1f5f9;");

        Label title = new Label("MY ACCOUNTS");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #123b68;");

        welcomeLabel = new Label();

        // list of the customer's accounts (shows the account type)
        Label listLabel = new Label("Choose an account:");
        accountList = new ListView<>();
        accountList.setMaxWidth(450);
        accountList.setPrefHeight(120);

        Button viewButton = new Button("VIEW TRANSACTIONS");
        viewButton.setStyle("-fx-background-color: #123b68; -fx-text-fill: white;");
        viewButton.setOnAction(e -> {
            viewAction.run();
        });

        // open a new account
        Label openLabel = new Label("Open a new account");
        openLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #123b68;");

        accountTypeBox = new ComboBox<>();
        accountTypeBox.getItems().add("Savings Account");
        accountTypeBox.getItems().add("Investment Account");
        accountTypeBox.getItems().add("Cheque Account");
        accountTypeBox.setPromptText("Select account type");
        accountTypeBox.setMaxWidth(300);

        branchField = new TextField();
        branchField.setPromptText("Branch");
        branchField.setMaxWidth(300);

        initialDepositField = new TextField();
        initialDepositField.setPromptText("Initial deposit (BWP)");
        initialDepositField.setMaxWidth(300);

        Label chequeLabel = new Label("Cheque account only:");

        companyField = new TextField();
        companyField.setPromptText("Company name");
        companyField.setMaxWidth(300);

        companyAddressField = new TextField();
        companyAddressField.setPromptText("Company address");
        companyAddressField.setMaxWidth(300);

        Button openButton = new Button("OPEN ACCOUNT");
        openButton.setStyle("-fx-background-color: #123b68; -fx-text-fill: white;");
        openButton.setOnAction(e -> {
            openAccountAction.run();
        });

        message = new Label();

        Button logoutButton = new Button("LOG OUT");
        logoutButton.setOnAction(e -> {
            logoutAction.run();
        });

        getChildren().addAll(
            title,
            welcomeLabel,
            listLabel,
            accountList,
            viewButton,
            openLabel,
            accountTypeBox,
            branchField,
            initialDepositField,
            chequeLabel,
            companyField,
            companyAddressField,
            openButton,
            message,
            logoutButton
        );
    }

    // methods the controller uses to put data in the screen

    public void setCustomerName(String name) {
        welcomeLabel.setText("Welcome, " + name);
    }

    // each item looks like: ACC-1001 - Savings Account - BWP 1200.00
    public void setAccounts(List<String> accounts) {
        accountList.setItems(FXCollections.observableArrayList(accounts));
    }

    public void setMessage(String text) {
        message.setText(text);
    }

    public void clearForm() {
        accountTypeBox.setValue(null);
        branchField.clear();
        initialDepositField.clear();
        companyField.clear();
        companyAddressField.clear();
    }

    // methods the controller uses to get what the user typed

    // returns the account number of the chosen account (or null if nothing chosen)
    public String getSelectedAccountNumber() {
        String selected = accountList.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return null;
        }
        return selected.split(" - ")[0];
    }

    public String getAccountType() {
        return accountTypeBox.getValue();
    }

    public String getBranch() {
        return branchField.getText();
    }

    public String getInitialDeposit() {
        return initialDepositField.getText();
    }

    public String getCompanyName() {
        return companyField.getText();
    }

    public String getCompanyAddress() {
        return companyAddressField.getText();
    }
}