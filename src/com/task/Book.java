package com.task;

public class Book {

	private String title;
	private String author;
	private boolean isIssued;

	public Book(String title, String author) {
		this.title = title;
		this.author = author;
		this.isIssued = false;
	}

	public String getTitle() {
		return title;
	}

	public boolean isIssued() {
		return isIssued;
	}

	public void issueBook() {
		if (!isIssued) {
			isIssued = true;
			System.out.println("Book issued successfully: " + title);
		} else {
			System.out.println("Book already issued: " + title);
		}
	}

	public void returnBook() {
		if (isIssued) {
			isIssued = false;
			System.out.println("Book returned successfully: " + title);
		} else {
			System.out.println("Book is not currently issued: " + title);
		}
	}

	@Override
	public String toString() {
		return title + " by " + author + (isIssued ? " (Issued)" : " (Available)");
	}
}
