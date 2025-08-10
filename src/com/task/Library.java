package com.task;

import java.util.ArrayList;
import java.util.Scanner;

public class Library {
	private ArrayList<Book> books;
	private User user;

	public Library(User user) {
		books = new ArrayList<>();
		this.user = user;
	}

	public void addBook(Book book) {
		books.add(book);
	}

	public void showBooks() {
		if (books.isEmpty()) {
			System.out.println("No books available.");
			return;
		}
		for (Book b : books) {
			System.out.println(b);
		}
	}

	public void issueBook(String title) {
		for (Book b : books) {
			if (b.getTitle().equalsIgnoreCase(title)) {
				b.issueBook(); // Book class handles the logic
				return;
			}
		}
		System.out.println("Book not found: " + title);
	}

	public void returnBook(String title) {
		for (Book b : books) {
			if (b.getTitle().equalsIgnoreCase(title)) {
				b.returnBook(); // Book class handles the logic
				return;
			}
		}
		System.out.println("Book not found: " + title);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Create user
		System.out.print("Enter User ID: ");
		int userId = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter User Name: ");
		String userName = sc.nextLine();
		User user = new User(userId, userName);

		Library library = new Library(user);

		// Add books
		System.out.print("Enter number of books to add: ");
		int numBooks = sc.nextInt();
		sc.nextLine();
		for (int i = 0; i < numBooks; i++) {
			System.out.print("Enter Book Title: ");
			String title = sc.nextLine();
			System.out.print("Enter Book Author: ");
			String author = sc.nextLine();
			library.addBook(new Book(title, author));
		}

		// Menu
		int choice;
		do {
			System.out.println("\n=== Library Menu ===");
			System.out.println("1. Show Books");
			System.out.println("2. Issue Book");
			System.out.println("3. Return Book");
			System.out.println("4. Exit");
			System.out.print("Enter choice: ");
			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				library.showBooks();
				break;
			case 2:
				System.out.print("Enter book title to issue: ");
				library.issueBook(sc.nextLine());
				break;
			case 3:
				System.out.print("Enter book title to return: ");
				library.returnBook(sc.nextLine());
				break;
			case 4:
				System.out.println("Exiting... Goodbye!");
				break;
			default:
				System.out.println("Invalid choice!");
			}
		} while (choice != 4);

		sc.close();
	}
}
