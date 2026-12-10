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
