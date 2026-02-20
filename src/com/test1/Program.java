package com.test1;

import java.security.acl.Group;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import com.model.Employee;
import com.model.Product;

public class Program {

	
	//Dupicate number finding
	public static void main1(String[] args) {

		List<Integer> nums = Arrays.asList(1,2,2,3,4,4,4,5,5);
		List<Integer> result = nums.stream()
			.distinct()
			.collect(Collectors.toList());
		
		System.out.println(result);
	}
	
	
	//Duplicate String findings
	public static void main2(String[] args) {
		List<String> fruits = Arrays.asList("apple","orange","apple","banana");
		List<String> collect = fruits.stream().distinct().collect(Collectors.toList());
		System.out.println(collect);
	}
	
	//Reverse each word of String
	public static void main3(String[] args) {
		String input = "Hello Java World";
		String[] str = input.split(" ");
		String collect = Stream.of(str).map(word -> new StringBuilder(word).reverse().toString())
				.collect(Collectors.joining(" "));
		System.out.println(collect);
	}
	
	//Find the sum of all digits of a number
	public static void main4(String[] args) {
		int input = 12345;
		IntStream stream = String.valueOf(input).chars();
		int sum = stream.map(ch -> Character.getNumericValue(ch)).sum();
		System.out.println(sum);
	}
	
	//Find the second largest number in the list of integers
	public static void main5(String[] args) {
		List<Integer> numbers = Arrays.asList(10,20,35,50,50,75,65);
		Integer result = numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		System.out.println(result);
	}
	
	//Find the frequency of each character in a given string
	public static void main6(String[] args) {
		String input = "Hello World";
		Map<Character, Long> collect = input.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(collect);
		
		
		Map<Character,Integer> map = new HashMap<Character, Integer>();
		for(int i = 0; i < input.length();i++) {
			char ch = input.charAt(i);
			map.put(ch, map.getOrDefault(ch, 0)+1);
		}
		System.out.println(map);
	}
	
	//Find the maximum number and minimum number in a list
	public static void main7(String[] args) {
		List<Integer> numbers = Arrays.asList(10,9,8,7,6,5,4,3,2,1);
		int max = numbers.stream().mapToInt(n -> n.intValue()).max().getAsInt();
		System.out.println(max);
		
		Integer min = numbers.stream().mapToInt(n -> n.intValue()).min().getAsInt();
		System.out.println(min);
	}
	
	//Sort a list of employee objects by their salary in ascending and descending order using a lambda expression
	public static void main8(String[] args) {
		List<Employee> list = new ArrayList<>();
		list.add(new Employee(1, "Ramesh", 30, 50000));
		list.add(new Employee(2, "Sanjay", 31, 45000));
		list.add(new Employee(3, "Pramod", 30, 250000));
		list.add(new Employee(4, "Raj", 34, 75000));
		Collections.sort(list, (e1,e2) -> e1.getSalary() - e2.getSalary());
		System.out.println(list);
		
		Collections.sort(list, (e1,e2) -> e2.getSalary() - e1.getSalary());
		System.out.println(list);
	}
	
	//Print even numbers from a List
	public static void main9(String[] args) {
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		List<Integer> collect = numbers.stream().filter(n -> (n %2 == 0)).collect(Collectors.toList());
		System.out.println(collect);
	}
	
	//Sort the List of Strings in Ascending and Descending order
	public static void main10(String[] args) {
		List<String> fruits = Arrays.asList("Banana","Apple","Mango","Grapes");
		List<String> collect = fruits.stream().sorted().collect(Collectors.toList());
		System.out.println(collect);

		//Reverse Order
		List<String> resuList = fruits.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(resuList);
	}
	
	//Find the square of the First three even numbers
	public static void main11(String[] args) {
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		List<Integer> result = numbers.stream().filter(n -> n%2 == 0).limit(3).map(x -> x *x).collect(Collectors.toList());
		System.out.println(result);
	}
	
	
	//Find the Average of a given List of Numbers
	public static void main12(String[] args) {
		List<Integer> numbers = Arrays.asList(10,20,30,40,50);
		double average = numbers.stream().mapToInt(n -> n.intValue()).average().getAsDouble();
		System.out.println(average);
	}

	//Convert a List of Strings to Uppercase and Lowercase
	public static void main13() {
		List<String> fruits = Arrays.asList("Apple","Banana","Mango","Cherry","Orange");
		List<String> upperList = fruits.stream().map(str -> str.toUpperCase()).collect(Collectors.toList());
		System.out.println(upperList);
		
		List<String> lowerList = fruits.stream().map(String::toLowerCase).collect(Collectors.toList());
		System.out.println(lowerList);
	}
	

	//Group Employees by Age
	public static void main14(String[] args) {
		List<Employee> list = new ArrayList<>();
		list.add(new Employee(1, "Ramesh", 30, 50000));
		list.add(new Employee(2, "Sanjay", 31, 45000));
		list.add(new Employee(3, "Pramod", 30, 250000));
		list.add(new Employee(4, "Raj", 34, 75000));
		
		Map<Integer, List<Employee>> map = list.stream().collect(Collectors.groupingBy(emp -> emp.getAge()));
		map.forEach((key,value) -> {
			System.out.println("\nAge : "+key);
			System.out.println("EMployees list : "+value);
		});
	}
	
	//Group methods by category using collect(Collectors.groupingBy() ) method
	public static void main15(String[] args) {
		List<Product> products = Arrays.asList(
				new Product("Laptop", "Electronics"),
				new Product("Shirt", "Clothing"),
				new Product("Phone", "Electronics"),
				new Product("Jeans", "Clothing"));
		
		Map<String, List<Product>> collect = products.stream().collect(Collectors.groupingBy(p -> p.getCategory()));
		collect.forEach((k,v) -> {
			System.out.println("Key :"+k);
			System.out.println("Value :"+v);
		});
	}
	
	//Find the age of a person if the birth date is given
	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in)){
			System.out.println("Enter DOB in YYYY-MM-DD format :");
			String DOBinString = sc.nextLine();
			LocalDate DOB = LocalDate.parse(DOBinString);
			Period age = Period.between(DOB, LocalDate.now());
			System.out.println("Age is :"+age.getYears());
		}
	}
	
}
