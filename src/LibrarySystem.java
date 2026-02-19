import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Book {
    private String title;
    private String author;
    private int quantity;
    private int totalCopies; 

    public Book(String title, String author, int quantity) {
        this.title = title;
        this.author = author;
        this.quantity = quantity;
        this.totalCopies = quantity;
    }

    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;
    }

    public int getQuantity() {
        return quantity;
    }
    
    public int getTotalCopies() {
        return totalCopies;
    }

    public void addQuantity(int qty) {
        quantity += qty;
        totalCopies += qty;
    }

    public void reduceQuantity(int qty) {
        quantity -= qty;
    }
}

public class LibrarySystem {

    private static Map<String, Book> library = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;

        do {
            System.out.println("\n=== Library System ===");
            System.out.println("1. Add Books");
            System.out.println("2. Borrow Books");
            System.out.println("3. Return Books");
            System.out.println("4. Exit");
            System.out.print("Please enter your selection: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number between 1 and 4.");
                scanner.next();
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    borrowBook();
                    break;
                case 3:
                    returnBook();
                    break;
                case 4:
                    System.out.println("Thanks for browsing. Goodbye!");
                    break;
                default:
                    System.out.println("That's not a valid option. Please enter a number between 1 and 4.");
            }
        } while (choice != 4);
    }

    private static void addBook() {
    System.out.print("What is the title of the book you would like to add? ");
    String inputTitle = scanner.nextLine();
    String key = inputTitle.toLowerCase();
    String formattedTitle = toTitleCase(inputTitle);

    System.out.print("Who is the author of the book? ");
    String author = scanner.nextLine();

    int quantity = getValidInt("How many books of this title are you adding? ", -1);

    if (library.containsKey(key)) {
        Book book = library.get(key);
        book.addQuantity(quantity);
        System.out.println(
            "Thank you! The inventory has been updated, there are now " + book.getQuantity() +
            " copy(ies) of \"" + book.getTitle() + "\"."
        );
    } else {
        library.put(key, new Book(formattedTitle, author, quantity));
        System.out.println(
            "Thank you for adding " + quantity +
            " copy(ies) of \"" + formattedTitle + "\" to the library!"
        );
    }
    }

    private static void borrowBook() {
	    System.out.print("What is the title of the book you would like to borrow? ");
	    String inputTitle = scanner.nextLine();
	    String key = inputTitle.toLowerCase();

	    if (!library.containsKey(key)) {
	        System.out.println("Sorry, \"" + inputTitle + "\" isn't currently available.");
	        showInventory();
	        return;
	    }
	    
	    Book book = library.get(key);
	    int available = book.getQuantity();

	    System.out.println(
	        "There are currently " + available +
	        " copy(ies) of \"" + book.getTitle() + "\" available."
	    );
	    
	    int quantity = getValidInt(
        	    "How many copies would you like to borrow? ", 
        	    available
        	);

	    book.reduceQuantity(quantity);
	    System.out.println(
	        "You've successfully borrowed " + quantity +
	        " copy(ies) of \"" + book.getTitle() + "\"."
	    );
	}
   
    private static void returnBook() {
	    System.out.print("What is the title of the book you would like to return? ");
	    String inputTitle = scanner.nextLine();
	    String key = inputTitle.toLowerCase();

	    if (!library.containsKey(key)) {
	        System.out.println("Oops, \"" + inputTitle + "\" does not belong to this library.");
	        showInventory();
	        return;
	    }

	    Book book = library.get(key);
	    int borrowedCopies = book.getTotalCopies() - book.getQuantity();

	    if (borrowedCopies == 0) {
	        System.out.println("Oops, there are no borrowed copies of \"" + book.getTitle() + "\" to return.");
	        return;
	    }

	    int quantity = getValidInt(
	    		"How many copies of \"" + book.getTitle() + "\" are you returning? ",
	    		borrowedCopies
	    		);

	    book.addQuantity(quantity);

	    System.out.println(
	        "Thank you. " + quantity +
	        " copy(ies) of \"" + book.getTitle() +
	        "\" have been successfully returned."
	    );
	}
   
    private static void showInventory() {
	    if (library.isEmpty()) {
	        System.out.println("The library is currently empty.");
	        return;
	    }

	    System.out.println("\nLibrary Inventory:");

	    for (Book book : library.values()) {
	        int borrowed = book.getTotalCopies() - book.getQuantity();
	        System.out.println(
	            "- " + book.getTitle() +
	            " by " + book.getAuthor() +
	            " (" + book.getQuantity() + " available, " + borrowed + " borrowed)"
	        );
	    }
	}
   
    private static int getValidInt(String prompt, int max) {
       int number;

       while (true) {
           System.out.print(prompt);

           if (!scanner.hasNextInt()) {
               System.out.println("Please enter a valid number.");
               scanner.next(); 
               continue;
           }

           number = scanner.nextInt();
           scanner.nextLine(); 
           if (number <= 0) {
               System.out.println("Please enter a number greater than zero.");
           } else if (max > 0 && number > max) {
               System.out.println("Please enter a number no greater than " + max + ".");
               showInventory();
           } else {
               break; 
           }
       }

       return number;
    }
   
    private static String toTitleCase(String input) {
       String[] words = input.trim().toLowerCase().split("\\s+");
       StringBuilder titleCase = new StringBuilder();

       for (String word : words) {
           if (!word.isEmpty()) {
               titleCase.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
           }
       }

       return titleCase.toString().trim();
   	}

}


