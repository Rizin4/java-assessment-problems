package com.assessment2;

import java.util.Arrays;
import java.util.List;

@FunctionalInterface
interface DiscountCalculator {
	double applyDiscount(double amount);
}

public class OnlineOrderProcessing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Order> orders = Arrays.asList(new Order(1, "Risin", 450d, "PLACED"),
				new Order(2, "Anirudh", 5005d, "DELIVERED"), new Order(3, "Rebin", 5500d, "CANCELLED"),
				new Order(4, "Gowry", 7005d, "DELIVERED"), new Order(4, "Ashfin", 4000d, "DELIVERED"));

		DiscountCalculator discountOrder = amount -> amount > 5000 ? amount -= (amount * 10 / 100) : amount;

		orders.stream().filter(o -> o.status.equalsIgnoreCase("DELIVERED")).
		forEach(o -> System.out.printf("Customer Name: " + o.customerName + "%n" + "Final amount: "
						+ discountOrder.applyDiscount(o.amount) + "%n%n"));		
//		System.out.println(orders);
	}
}
class Order {
	int orderId;
	String customerName;
	double amount;
	String status;

	public Order(int orderId, String customerName, double amount, String status) {
		this.orderId = orderId;
		this.customerName = customerName;
		this.amount = amount;
		this.status = status;
	}
	@Override
	public String toString() {
		return customerName + " " + amount;
	}
}
