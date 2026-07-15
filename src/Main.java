
void main() {
    Scanner scanner = new Scanner(System.in);
   int correctPin = 1234 ;
   int maxAttempts = 3;
   int attemptsUsed = 0;
   int choice = 0;
   double balance = 2500.75;
    int successfulTransactionCounter = 0;


    while (maxAttempts > attemptsUsed)
   {
    System.out.println("Enter your 4-digit PIN: ");
    int enteredPin = scanner.nextInt();
    attemptsUsed++;
    if (enteredPin == correctPin)
    {
        System.out.println("Welcome to the ATM.");
        break;
    }
    else {
        int remainingAttempts = maxAttempts- attemptsUsed;
        if (remainingAttempts > 0) {
            System.out.println("Incorrect PIN. You have " + remainingAttempts + " attempt(s) remaining.");
        } else {
            System.out.println("Your account has been locked.");
            System.exit(0);

        }

    }
   }



    do {
        System.out.println("\n========= ATM =========");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Show Account Status");
        System.out.println("5. Exit");
        System.out.println("=======================");
        System.out.print("Choose an option: ");
        choice = scanner.nextInt();
        switch (choice)
        {
            case 1 :
                System.out.println("Current Balance"+ balance);
                break;
            case 2 :
                System.out.println("Enter Your Deposite");
                double depositeAmount = scanner.nextDouble();
                if (depositeAmount > 0) {
                    balance += depositeAmount;
                    successfulTransactionCounter++ ;
                    System.out.println("Updated Balance: " + balance);
                }
                else{
                    System.out.println("Invalid amount.");
                }
                break;
            case 3:
                System.out.print("Enter withdrawal amount: ");
                double withdrawAmount = scanner.nextDouble();

                if (withdrawAmount == 0) {
                    System.out.println("Transaction cancelled.");
                } else if (withdrawAmount < 0) {
                    System.out.println("Invalid amount.");
                } else if (withdrawAmount > balance) {
                    System.out.println("Insufficient balance.");
                } else {
                    balance -= withdrawAmount;
                    successfulTransactionCounter++;
                    System.out.println("Updated Balance: " + balance);
                    if (balance == 0) {
                        System.out.println("Warning: Your account is empty.");
                    }
                }
                break;

            case 4:
                if (balance >= 5000) {
                    System.out.println("VIP Customer");
                } else if (balance >= 1000 && balance <= 4999.99) {
                    System.out.println("Regular Customer");
                } else {
                    System.out.println("Low Balance");
                }
                break;
            case 5:
                System.out.println("Thank you for using our ATM.");
                System.out.println("Total successful transactions: " + successfulTransactionCounter);
                break;

            default:
                System.out.println("Invalid option.");
                break;



        }

    }while (choice != 5);

}
