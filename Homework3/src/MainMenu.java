
import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String bookA = "Book_A";
        String bookB = "Book_B";
        String bookC = "Book_C";
        boolean inMenu = true;
        boolean ownbookA = true;
        boolean ownbookB = true;
        boolean ownbookC = false;
        boolean inreturnBook = false;
        boolean inborrowBook = false;
        boolean inpaylateFees = false;
        double lateFees = (double)0.0F;

        while(inMenu) {
            System.out.println("***************");
            System.out.println("LIBRARY PROGRAM");
            System.out.println("***************");
            System.out.println("1. Borrow a new book");
            System.out.println("2. Return a book");
            System.out.println("3. Pay late fees");
            System.out.println("4. Exit");
            System.out.print("Enter your choice  :  ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> inborrowBook = true;
                case 2 -> inreturnBook = true;
                case 3 -> inpaylateFees = true;
                case 4 -> inMenu = false;
                default -> System.out.println("INVALID INPUT");
            }

            if (inreturnBook) {
                System.out.println("***********");
                System.out.println("RETURN BOOK");
                if (ownbookA) {
                    System.out.println("1. " + bookA);
                }

                if (ownbookB) {
                    System.out.println("2. " + bookB);
                }

                if (ownbookC) {
                    System.out.println("3. " + bookC);
                }

                System.out.println("4. Return to menu");
                System.out.println("*********************************");
                System.out.println("What book would you like to Return?");
                System.out.println("Enter you choice:  ");
                choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        if (ownbookA) {
                            System.out.println("****************************");
                            System.out.println("You have returned " + bookA + "!");
                            ownbookA = false;
                            inreturnBook = false;
                        } else {
                            System.out.println("**************");
                            System.out.println("INVALID INPUT");
                            inreturnBook = false;
                        }
                        break;
                    case 2:
                        if (ownbookB) {
                            System.out.println("****************************");
                            System.out.println("You have returned " + bookB + "!");
                            ownbookB = false;
                            inreturnBook = false;
                        } else {
                            System.out.println("**************");
                            System.out.println("INVALID INPUT");
                            inreturnBook = false;
                        }
                        break;
                    case 3:
                        if (ownbookC) {
                            System.out.println("****************************");
                            System.out.println("You have returned " + bookC + "!");
                            ownbookC = false;
                            inreturnBook = false;
                        } else {
                            System.out.println("**************");
                            System.out.println("INVALID INPUT");
                            inreturnBook = false;
                        }
                        break;
                    case 4:
                        inreturnBook = false;
                }
            }

            if (inborrowBook) {
                System.out.println("***********");
                System.out.println("BORROW BOOK");
                if (!ownbookA) {
                    System.out.println("1. " + bookA);
                }

                if (!ownbookB) {
                    System.out.println("2. " + bookB);
                }

                if (!ownbookC) {
                    System.out.println("3. " + bookC);
                }

                System.out.println("4. Return to menu");
                System.out.println("*********************************");
                System.out.println("What book would you like to Borrow?");
                System.out.println("Enter you choice:  ");
                choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        if (!ownbookA) {
                            System.out.println("****************************");
                            System.out.println("You have borrowed " + bookA + "!");
                            ownbookA = true;
                            inborrowBook = false;
                        } else {
                            System.out.println("**************");
                            System.out.println("INVALID INPUT");
                            inborrowBook = false;
                        }
                        break;
                    case 2:
                        if (!ownbookB) {
                            System.out.println("****************************");
                            System.out.println("You have borrowed " + bookB + "!");
                            ownbookB = true;
                            inborrowBook = false;
                        } else {
                            System.out.println("**************");
                            System.out.println("INVALID INPUT");
                            inborrowBook = false;
                        }
                        break;
                    case 3:
                        if (!ownbookC) {
                            System.out.println("****************************");
                            System.out.println("You have borrowed " + bookC + "!");
                            ownbookC = true;
                            inborrowBook = false;
                        } else {
                            System.out.println("**************");
                            System.out.println("INVALID INPUT");
                            inborrowBook = false;
                        }
                        break;
                    case 4:
                        inborrowBook = false;
                        break;
                    default:
                        System.out.println("INVALID INPUT");
                        inborrowBook = false;
                }
            }

            if (inpaylateFees) {
                System.out.println("**************");
                System.out.println("If returned late, your late fees are: ");
                System.out.println("$" + lateFees);
                System.out.println("**************");
                System.out.println("Press 4 to Exit");
                System.out.println("**************");
                System.out.println("Enter you choice:  ");
                choice = scanner.nextInt();
                if (choice == 4) {
                    inpaylateFees = false;
                } else {
                    System.out.println("**************");
                    System.out.println("INVALID INPUT");
                    inpaylateFees = false;
                }
            }
        }

        scanner.close();
    }
}
