package com.assessment1;

public class ProductNameFilter {
	void clean(String str) {
		String cleanProduct = str.trim().toLowerCase();
		System.out.println("Cleaned Name: "  + cleanProduct); 
		System.out.println("Starts with 'pro': " + cleanProduct.startsWith("pro"));
		System.out.println("Contains 'max': " + cleanProduct.contains("max"));
		System.out.println("Length: " + cleanProduct.length());
	}
	public static void main(String[] args) {
		ProductNameFilter product = new ProductNameFilter();
		product.clean("  ProMax  Charger ");
	}	
}