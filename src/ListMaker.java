import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {
    private static  ArrayList<String> myArray = new ArrayList<>();

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String userChoice ;
        boolean userQuit = false;


        do {
            displayList();
            System.out.println("A – Add an item to the list");
            System.out.println("D – Delete an item from the list");
            System.out.println("I – Insert an item into the list");
            System.out.println("P – Print (i.e. display) the list");
            System.out.println("Q – Quit the program");

            userChoice = SafeInput.getRegExString(in,"Choose your menu option", "^[AaDdIiPpQq]$").toUpperCase();


            switch (userChoice){
                case "A" : //add item at the end of the list
                    addToList(in);
                    break;

                case "D" : // delete item at index
                    deleteFromList(in);
                    break;

                case "I" : // insert item at index
                    insertAtLocation(in);
                    break;

                case "P": // print list
                    displayList();
                    break;

                case "Q": // quit program
                    userQuit = SafeInput.getYNConfirm(in, "Would you really like to quit?");

            } // end of switch
        } // end of do

        while (!userQuit);

    } // end of main

    public static void addToList(Scanner in){
        myArray.addLast(SafeInput.getNonZeroLenString(in,"What do you want to add to the list?"));
    }

    public static void deleteFromList(Scanner in){
        if (myArray.isEmpty()){
            System.out.println("The list is already empty.");
        } else {
            displayList();
            myArray.remove((SafeInput.getRangedInt(in, "Choice which item to remove", 1, myArray.size())) - 1);
        }
    }

    public static void insertAtLocation(Scanner in){
        displayList();
        myArray.add((SafeInput.getRangedInt(in,"Where would you like to add an item?", 1, myArray.size()+1)-1),SafeInput.getNonZeroLenString(in, "What would you like to add?"));
    }

    public static void displayList() {
        System.out.println();
        System.out.println("The List");

        if (myArray.isEmpty()) {
            System.out.println("(empty)");
        } else {
            for (int i = 0; i < myArray.size(); i++) {
                System.out.print((i + 1) + ". " + myArray.get(i));

                if (i < myArray.size() - 1) {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        System.out.println();
    }

    }



