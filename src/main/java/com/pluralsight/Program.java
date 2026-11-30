package com.pluralsight.loops;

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
        people.add(new Person("Zebaniah", "Hughes", 9));
        people.add(new Person("Emily", "Johnson", 25));
        people.add(new Person("Michael", "Smith", 45));
        people.add(new Person("Sarah", "Brown", 37));
        people.add(new Person("David", "Wilson", 52));
        people.add(new Person("Maria", "Garcia", 28));

        // Search for a person
        System.out.print("Enter a first or last name to search: ");
        String searchName = scanner.nextLine();

        System.out.println("\nSearch results:");

        for (Person person : people) {
            if (person.getFirstName().equalsIgnoreCase(searchName)
                    || person.getLastName().equalsIgnoreCase(searchName)) {
                System.out.println(person);
            }
        }

        // Calculate average age
        int totalAge = 0;

        for (Person person : people) {
            totalAge += person.getAge();
        }

        double averageAge = (double) totalAge / people.size();
        System.out.println("\nAverage age: " + averageAge);

        // Find oldest person
        Person oldest = people.get(0);

        for (Person person : people) {
            if (person.getAge() > oldest.getAge()) {
                oldest = person;
            }
        }

        System.out.println("Oldest person: " + oldest);

        // Find youngest person
        Person youngest = people.get(0);

        for (Person person : people) {
            if (person.getAge() < youngest.getAge()) {
                youngest = person;
            }
        }

        System.out.println("Youngest person: " + youngest);

        scanner.close();
    }
}