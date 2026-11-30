package com.pluralsight.streams;

import com.pluralsight.Person;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create a list of people
        List<Person> people = new ArrayList<>();

        // Add people to the list
        people.add(new Person("Dana", "Wyatt", 63));
        people.add(new Person("Zachary", "Westly", 31));
        people.add(new Person("Elisha", "Aslan", 14));
        people.add(new Person("Ian", "Auston", 16));
        people.add(new Person("Zebaniah", "Williams", 9));
        people.add(new Person("Emily", "Johnson", 25));

        // Search for a person
        System.out.print("Enter a person's first name to search: ");
        String searchName = scanner.nextLine();

        System.out.println("\nSearch results:");

        people.stream()
                .filter(person -> person.getFirstName().equalsIgnoreCase(searchName))
                .forEach(System.out::println);

        // Find the oldest person
        Person oldestPerson = people.stream()
                .max((p1, p2) -> Integer.compare(p1.getAge(), p2.getAge()))
                .orElse(null);

        if (oldestPerson != null) {
            System.out.println("\nOldest person:");
            System.out.println(oldestPerson);
        }

        // Find the youngest person
        Person youngestPerson = people.stream()
                .min((p1, p2) -> Integer.compare(p1.getAge(), p2.getAge()))
                .orElse(null);

        if (youngestPerson != null) {
            System.out.println("\nYoungest person:");
            System.out.println(youngestPerson);
        }

        scanner.close();
    }
}