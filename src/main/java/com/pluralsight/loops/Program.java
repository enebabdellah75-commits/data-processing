package com.pluralsight.loops;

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
        people.add(new Person("Zephaniah", "Hughes", 9));
        people.add(new Person("Ezra", "Aiden", 17));
        people.add(new Person("Sarah", "Johnson", 25));
        people.add(new Person("Michael", "Smith", 42));
        people.add(new Person("Emily", "Brown", 35));
        people.add(new Person("David", "Wilson", 22));

        // Search for a person
        System.out.print("Enter a first or last name to search: ");
        String searchName = scanner.nextLine();

        System.out.println("\nSearch Results:");

        // Traditional for loop to search
        boolean found = false;

        for (int i = 0; i < people.size(); i++) {

            Person person = people.get(i);

            if (person.getFirstName().equalsIgnoreCase(searchName)
                    || person.getLastName().equalsIgnoreCase(searchName)) {

                System.out.println(person);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching person found.");
        }

        // Calculate average age
        int totalAge = 0;

        for (int i = 0; i < people.size(); i++) {
            totalAge += people.get(i).getAge();
        }

        double averageAge = (double) totalAge / people.size();

        System.out.println("\nAverage Age: " + averageAge);

        // Find oldest and youngest
        Person oldest = people.get(0);
        Person youngest = people.get(0);

        for (int i = 0; i < people.size(); i++) {

            Person person = people.get(i);

            if (person.getAge() > oldest.getAge()) {
                oldest = person;
            }

            if (person.getAge() < youngest.getAge()) {
                youngest = person;
            }
        }

        System.out.println("Oldest Person: " + oldest);
        System.out.println("Youngest Person: " + youngest);

        scanner.close();
    }
}
