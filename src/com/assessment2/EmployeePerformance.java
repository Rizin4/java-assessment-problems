package com.assessment2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class EmployeePerformance {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> employees = Arrays.asList(
				new Employee(1, "Rizin", "IT", 70),
				new Employee(2, "Rebin", "Media", 89),
				new Employee(3, "Ashfin", "Marketing", 91));
		
		Predicate<Employee> isEligible = (emp) -> emp.score >= 75; 
		List<String> eligibleList = employees.stream().
				filter(isEligible).
				sorted(Comparator.comparingInt((Employee emp) -> emp.score).reversed()).
				map(emp -> emp.name).toList();
		System.out.println(eligibleList);
	}
}
class Employee{
	int id;
	String name;
	String department;
	int score;
	
	public Employee(int id, String name, String department, int score) {
		this.id = id;
		this.name = name;
		this.department = department;
		this.score = score;
	}
}
