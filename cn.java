// SRP: Separate interfaces for separate responsibilities
interface OrderCalculation {
    void calculateTotal();}
interface Payment {
    void pay();}
interface Notification {
    void sendNotification();}
interface Database {
    void saveOrder();}
interface Discount {
    double calculateDiscount(double amount);}
// ISP: Online customers need tracking
interface DeliveryTracking {
    void trackDelivery();}
// ISP: In-store customers do not need tracking
interface InStoreOrder {
    void placeOrder();}
// OCP + LSP: New payment methods can be added without changing existing code
class CashPayment implements Payment {
public void pay() {  System.out.println("Cash payment");}}
class CardPayment implements Payment {
    public void pay() {     System.out.println("Card payment");  }}
class BkashPayment implements Payment {
    public void pay() {
        System.out.println("Bkash payment");}}
class NagadPayment implements Payment {
    public void pay() {
        System.out.println("Nagad payment")  : }}
// OCP + LSP: Notification implementations are interchangeable
class EmailNotification implements Notification {
    public void sendNotification() {
        System.out.println("Email notification sent");}}
class SMSNotification implements Notification {
    public void sendNotification() {
   System.out.println("SMS notification sent");}}
// OCP + Strategy Pattern: Different discount policies
class RegularDiscount implements Discount {
    public double calculateDiscount(double amount) {
        return amount * 0.05;  }}
class PremiumDiscount implements Discount {
    public double calculateDiscount(double amount) {
        return amount * 0.10; }}
// SRP: Order calculation has its own class
class OrderCalculator implements OrderCalculation {
    public void calculateTotal() {
        System.out.println("Calculating order total");  }}
// SRP: Database responsibility
class OrderDatabase implements Database {
    public void saveOrder() {
        System.out.println("Order saved to database"); }}
// ISP: Online customer supports delivery tracking
class OnlineCustomer implements DeliveryTracking {
    public void trackDelivery() {
        System.out.println("Tracking online delivery"); }}
// ISP: In-store customer does not implement tracking
class StoreCustomer implements InStoreOrder {
    public void placeOrder() {
        System.out.println("In-store order placed");  }}
// DIP: High-level class depends on abstractions
class Order {
    private Payment payment;
    private Notification notification;
    private Discount discount;
    Order(Payment payment, Notification notification, Discount discount) {
        this.payment = payment;
        this.notification = notification;
        this.discount = discount;  }
    public void processOrder(double amount) {
        System.out.println("Order processing");
        payment.pay();
        notification.sendNotification();
        double d = discount.calculateDiscount(amount);
        System.out.println("Discount: " + d);
        System.out.println("Final amount: " + (amount - d));}}
// Main class
public class Main {
    public static void main(String[] args) {
        // Payment + Notification + Discount
        Order o1 = new Order(
            new BkashPayment(),
            new EmailNotification(),
            new RegularDiscount() );
   o1.processOrder(550);
        System.out.println("----------------");
        // Different implementations can be substituted
        Order o2 = new Order(
            new NagadPayment(),
            new SMSNotification(),
            new PremiumDiscount() );
        o2.processOrder(1000);
        System.out.println("----------------");
        // Online customer
        OnlineCustomer c1 = new OnlineCustomer();
        c1.trackDelivery();
        // In-store customer
        StoreCustomer c2 = new StoreCustomer();
        c2.placeOrder(); }} Order processing
Bkash payment
Email notification sent
Discount: 27.5
Final amount: 522.5
----------------
Order processing
Nagad payment
SMS notification sent
Discount: 100.0
Final amount: 900.0
----------------
Tracking online delivery
In-store order placed 
  SRP	Calculating order total / Order saved to database
OCP	Bkash payment, Nagad payment
LSP	Bkash-er jayga Nagad or Cash use korleo payment kaj kore
ISP	Tracking online delivery, In-store order placed
DIP	Payment ও notification constructor diye chnage
    interface Coffee { // Component
String getDescription();
int getCost();
}c
lass PlainCoffee implements Coffee { // Concrete component
public String getDescription() { return "Plain Coffee"; }
public int getCost() { return 100; }
}a
bstract class CoffeeDecorator implements Coffee { // Decorator
protected Coffee coffee;
CoffeeDecorator(Coffee c) { this.coffee = c; }
}c
lass Milk extends CoffeeDecorator { // Concrete decorators
Milk(Coffee c) { super(c); }
public String getDescription() {
return coffee.getDescription() + ", Milk";
}
public int getCost() { return coffee.getCost() + 20; }
}c
lass Sugar extends CoffeeDecorator {
Sugar(Coffee c) { super(c); }
public String getDescription() {
return coffee.getDescription() + ", Sugar";
}
public int getCost() { return coffee.getCost() + 10; }
}
public class Main {
public static void main(String[] args) {
Coffee order = new Sugar(new Milk(new PlainCoffee()));
System.out.println(order.getDescription()
+ " = " + order.getCost() + " Tk");
}
} interface PaymentStrategy {
    void pay(int amount);
}
class CardPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " Tk by card");  }}
class MobileBanking implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " Tk by mobile banking");  }}
// Discount Strategy
interface DiscountStrategy {
    int getDiscount(int amount);}
class PremiumDiscount implements DiscountStrategy {
    public int getDiscount(int amount) {
        return amount * 10 / 100;  }}
class RegularDiscount implements DiscountStrategy {
    public int getDiscount(int amount) {
        return 0;   }}
// Context
class ShoppingCart {
    private PaymentStrategy strategy;
    private DiscountStrategy discount;
    void setStrategy(PaymentStrategy s) {
        strategy = s; }
    void setDiscount(DiscountStrategy d) {
        discount = d; }
    void checkout(int amount) {
        int d = discount.getDiscount(amount);
        int finalAmount = amount - d;
        System.out.println("Subtotal: " + amount);
        System.out.println("Discount: " + d);
        System.out.println("Final amount: " + finalAmount);
        strategy.pay(finalAmount); }}
public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.setDiscount(new PremiumDiscount());
        cart.setStrategy(new CardPayment());
        cart.checkout(1500);
        cart.setDiscount(new RegularDiscount());
        cart.setStrategy(new MobileBanking());
        cart.checkout(800);  }}
2.class Member { private static int counter = 100;
    private int memberId;
    private String name;
    private int maxBooksAllowed = 3;
    public Member(String name) {
        memberId = ++counter;
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Error: Name cannot be blank!");
            this.name = "Guest";
        } else this.name = name;   }
    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public int getMaxBooksAllowed() { return maxBooksAllowed; }
    public void describe() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Name: " + name);
        System.out.println("Book Limit: " + getMaxBooksAllowed());   }}
class PremiumMember extends Member {
    private double annualFee;
    public PremiumMember(String name, double annualFee) {
        super(name); this.annualFee = annualFee;}
    @Override
    public int getMaxBooksAllowed() {
        return 3 + (int)(annualFee / 1000); }
    @Override
    public void describe() {
        super.describe();
        System.out.println("Annual Fee: " + annualFee); }}
class StudentMember extends Member {
    private int semester;
    public StudentMember(String name, int semester) {
        super(name);
        this.semester = semester;  }
    @Override
    public int getMaxBooksAllowed() {
        if (semester >= 1 && semester <= 4) return 2;
        else if (semester >= 5 && semester <= 8) return 4;
        return 3;}}
public class Main {
    public static void main(String[] args) {
        Member m1 = new Member("Arpita");
        PremiumMember m2 = new PremiumMember("Trisha", 5500);
        StudentMember m3 = new StudentMember("Nadia", 6);
        Member m4 = new Member("");
        System.out.println("\n--- Normal Member ---");
        m1.describe();
        System.out.println("Maximum Books: " + m1.getMaxBooksAllowed());
        System.out.println("\n--- Premium Member ---");
        m2.describe();
        System.out.println("Maximum Books: " + m2.getMaxBooksAllowed());
        System.out.println("\n--- Student Member ---");
        m3.describe();
        System.out.println("Maximum Books: " + m3.getMaxBooksAllowed());
        System.out.println("\n--- Invalid Member ---");
        m4.describe();
        System.out.println("Maximum Books: " + m4.getMaxBooksAllowed());  }}
Error: Name cannot be blank!
--- Normal Member ---
Member ID: 101
Name: Arpita
Book Limit: 3
Maximum Books: 3
--- Premium Member ---
Member ID: 102
Name: Trisha
Book Limit: 8
Annual Fee: 5500.0
Maximum Books: 8
--- Student Member ---
Member ID: 103
Name: Nadia
Book Limit: 4
Maximum Books: 4
--- Invalid Member ---
Member ID: 104
Name: Guest
Book Limit: 3
Maximum Books: 3
3.
abstract class PaymentMethod {
    protected String payerName;
    public PaymentMethod(String payerName) {
        this.payerName = payerName;}
    public abstract boolean processPayment(double amount);
    public void printReceipt(double amount, boolean success) {
        System.out.println("Payer: " + payerName + " | Amount: Tk. " + amount+ " | Status: " + (success ? "Successful" : "Failed"));  }}
class CreditCardPayment extends PaymentMethod {
    private String cardNumber;
    public CreditCardPayment(String payerName, String cardNumber) {
        super(payerName);
        this.cardNumber = cardNumber;  }
    @Override
    public boolean processPayment(double amount) {
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            System.out.println("Error: Invalid card number!");
            return false;   }
        return true; }}
class MobileWalletPayment extends PaymentMethod {
    private double walletBalance;
    public MobileWalletPayment(String payerName, double walletBalance) {
        super(payerName);
        this.walletBalance = walletBalance; }
    @Override
    public boolean processPayment(double amount) {
        if (amount > walletBalance) {
            System.out.println("Error: Insufficient wallet balance!");
           return false;}
        walletBalance -= amount;
        return true;  }}
class CashPayment extends PaymentMethod {
    private double cashTendered;
    public CashPayment(String payerName, double cashTendered) {
        super(payerName);
        this.cashTendered = cashTendered;   }
    @Override
    public boolean processPayment(double amount) {
        if (cashTendered < amount) {
            System.out.println("Error: Insufficient cash!");
            return false;   }
        System.out.println("Change Due: Tk. " + (cashTendered - amount));
        return true; }}
public class Main {
    public static void main(String[] args) {
        PaymentMethod[] payments = {
            new CreditCardPayment("Arpita", "1234567890123456"),
            new MobileWalletPayment("Trisha", 500),
            new CashPayment("Nadia", 1000)
        };
        double[] amounts = {2000, 800, 600};
        for (int i = 0; i < payments.length; i++) {
            System.out.println("\n--- Payment " + (i + 1) + " ---");
            boolean result = payments[i].processPayment(amounts[i]);
            payments[i].printReceipt(amounts[i], result);  }}}
--- Payment 1 ---
Payer: Arpita | Amount: Tk. 2000.0 | Status: Successful
--- Payment 2 ---
Error: Insufficient wallet balance!
Payer: Trisha | Amount: Tk. 800.0 | Status: Failed
--- Payment 3 ---
Change Due: Tk. 400.0
Payer: Nadia | Amount: Tk. 600.0 | Status: Successful

