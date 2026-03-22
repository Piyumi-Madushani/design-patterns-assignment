/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;

/**
 *
 * @author piyumi
 */
public class Main {
    public static void main(String[] args) {
        OldPaymentSystem oldSystem = new OldPaymentSystem();
        PaymentProcessor adapter = new PaymentAdapter(oldSystem);
        adapter.processPayment("5000");
    }
}