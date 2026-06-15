//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Main {
    void main() {
        double balance = 5000;
        double INTEREST_RATE = 0.17;
        double monthOneInterest = balance * INTEREST_RATE;
        balance = balance + monthOneInterest;
        System.out.println("The first month interest is $" + monthOneInterest +
                ", bringing the balance to $" + balance + ".");
        double monthTwoInterest = balance * INTEREST_RATE;
        balance = balance + monthTwoInterest;
        System.out.println("The second month interest is $" + monthTwoInterest +
                ", bringing the balance to $" + balance + ".");
    }
}
//A program that starts with a credit card balance of $5000 and then calculates the
//interest at a rate of 17%. Assume the user does not make any payments.
// Display the interest due after one month and again after two months.