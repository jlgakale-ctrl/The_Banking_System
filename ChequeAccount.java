package model;

public class ChequeAccount extends Account {

    private String employerName;
    private String employerAddress;

    public ChequeAccount(String accountNumber, double balance,
     String branch, String employerName,
        String employerAddress) {

        super(accountNumber, balance, branch);

        if (employerName == null || employerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter employer name");
        }

        if (employerAddress == null || employerAddress.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter employer address");
        }

        this.employerName = employerName;
        this.employerAddress = employerAddress;
    }

    public String getEmployerName() {
        return employerName;
    }

    public String getEmployerAddress() {
        return employerAddress;
    }

    @Override
    public String getAccountType() {
        return "Cheque Account";
    }

    @Override
    public String getAccountDetails() {

        return super.getAccountDetails() +
        "\nEmployer Name: " + employerName +
        "\nEmployer Address: " + employerAddress;
    }
}