class AmazonAccount {
    String username;
    String password;
    long contact;
    String email;
    Address address;

    AmazonAccount() {
    }

    AmazonAccount(String username, String password,
                  long contact, String email, Address address) {
        this.username = username;
        this.password = password;
        this.contact = contact;
        this.email = email;
        this.address = address;
    }

    public void displayAmazonInfo() {
        System.out.println("\n--- Amazon Account Info ---\n");
        System.out.println("Username : " + username);
        System.out.println("Password : ******");
        System.out.println("Contact  : " + contact);
        System.out.println("Email    : " + email);

        if (address != null) {
            address.displayAddress();
        }
    }
}
class Address {
    String city;
    String district;
    String state;
    int pincode;

    Address(String city, String district, String state, int pincode) {
        this.city = city;
        this.district = district;
        this.state = state;
        this.pincode = pincode;
    }

    public void displayAddress() {
        System.out.println("\n--- Address Details ---");
        System.out.println("City     : " + city);
        System.out.println("District : " + district);
        System.out.println("State    : " + state);
        System.out.println("Pincode  : " + pincode);
    }
}
class Bank {
    String name;
    String ifscCode;
    long accountNum;
    double balance;

    Bank(String name, String ifscCode, double balance) {
        this.name = name;
        this.ifscCode = ifscCode;
        this.accountNum = 38686823524L;
        this.balance = balance;
    }

    public void displayBank() {
        System.out.println("\n--- Bank Details ---");
        System.out.println("Name           : " + name);
        System.out.println("IFSC Code      : " + ifscCode);
        System.out.println("Account Number : " + accountNum);
        System.out.println("Balance        : " + balance);
    }
}
class AmazonPay extends AmazonAccount {
    String upiId;
    Bank bank;
    int pin;
    double wallet;

    AmazonPay() {
        super();
    }

    AmazonPay(String upiId, Bank bank, int pin, double wallet,
              String username, String password, long contact,
              String email, Address address) {

        super(username, password, contact, email, address);
        this.upiId = upiId;
        this.bank = bank;
        this.pin = pin;
        this.wallet = wallet;
    }

    public void displayAmazonPay() {
        displayAmazonInfo();

        System.out.println("\n--- Amazon Pay Details ---");
        System.out.println("UPI ID : " + upiId);
        System.out.println("PIN    : ****");
        System.out.println("Wallet : " + wallet + " Rs");

        if (bank != null) {
            bank.displayBank();
        }
    }
}
class DriverExampleAmazon {
    public static void main(String[] args) {

        Address address = new Address("Shahada", "Nandurbar", "MH", 425409);

        Bank bank = new Bank("Om Patil", "SBIN0000480", 500000);

        AmazonPay pay = new AmazonPay(
                "om8780@ybl",
                bank,
                1287,
                15000,
                "Om",
                "Om@8780",
                8780176999L,
                "om8780@gmail.com",
                address
        );

        pay.displayAmazonPay();
    }
}