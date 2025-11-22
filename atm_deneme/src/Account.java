import java.util.Date;
public class Account {
    private int ID;
    private double balance;
    private double annualInterestRate;
    private Date dateCreated;

    //contructors
    public Account(){ //default
        this.dateCreated = new Date();
    }
    public Account (int id, double balance){
        this.ID = id;
        this.balance = balance;
        this.dateCreated = new Date();
    }
    public Account (int id, double balance,double annualInterestRate){
        this.ID = id;
        this.balance = balance;
        this.annualInterestRate = annualInterestRate;
        this.dateCreated = new Date();
    }
    //getter
    public double getBalance(){
        return balance;
    }
    public Date getDateCreated(){
        return dateCreated;
    }
    //setter
    public void setID(int ID){
        this.ID = ID;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
    public void setAnnualInterestRate(double annualInterestRate){
        this.annualInterestRate = annualInterestRate;
    }
    public void setDateCreated(Date dateCreated){
        this.dateCreated = dateCreated;
    }
    // methods
    public double getMonthlyInterestRate(){
        return  (annualInterestRate / 100) /12;
    }
    public double getMonthlyInterest(){
        return balance * getMonthlyInterestRate();
    }
    public void deposit(double amount){ // para yatırmak
        balance = balance + amount;
        System.out.println("Deposit is executed successfully ! +" + amount );
    }
    public void withdraw(double amount){ // para çekmek
        if (amount > balance){
            System.out.println("Your balance is not enough !");
        }
        else{
            balance = balance - amount;
            System.out.println("Withdraw is executed successfully ! -" + amount );
        }
    }
}
