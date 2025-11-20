package com.example.taskmanager;

import java.util.Scanner;

public class TaskManager {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskService service = new TaskService();

        System.out.println("=== Task Manager ===");

        while (true) {
            System.out.println("\n1. Neue Aufgabe");
            System.out.println("2. Liste anzeigen");
            System.out.println("3. Als erledigt markieren");
            System.out.println("4. Löschen");
            System.out.println("0. Beenden");
            System.out.print(">> ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("Titel: ");
                    String title = scanner.nextLine();
                    Task task = service.create(title);
                    System.out.println("Erstellt: " + task);
                }
                case 2 -> {
                    service.list().forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("Task ID: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    if (service.complete(id))
                        System.out.println("Erledigt.");
                    else
                        System.out.println("Nicht gefunden.");
                }
                case 4 -> {
                    System.out.print("Task ID: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    service.delete(id);
                    System.out.println("Gelöscht.");
                }
                case 0 -> {
                    System.out.println("Bye.");
                    return;
                }
                default -> System.out.println("Falsche Eingabe.");
            }
        }
    }
}
