import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {
    private static  ArrayList<String> myArray = new ArrayList<>();

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //ArrayList<String> myArray = new ArrayList<>();
        String userChoice = "";
        String userInput = "";
        boolean userQuit = false;


        do {
            System.out.println("A – Add an item to the list");
            System.out.println("D – Delete an item from the list");
            System.out.println("I – Insert an item into the list");
            System.out.println("P – Print (i.e. display) the list");
            System.out.println("Q – Quit the program");

            userChoice = SafeInput.getRegExString(in,"Choose your menu option", "^[AaDdIiPpQq]$").toUpperCase();


            switch (userChoice){
                case "A" : //add item at the end of the list
                    //myArray.addLast(SafeInput.getNonZeroLenString(in,"What do you want to add to the list?"));
                    AddToList(in);
                    break;
                case "D" : // delete item at index
                    //myArray.remove(SafeInput.getRangedInt(in,"Choice which item to remove", 0, myArray.size()));
                    DeleteFromList(in);
                    break;
                case "I" : // insert item at index
                    //myArray.add(SafeInput.getRangedInt(in,"Where would you like to add an item?", 0, myArray.size()),SafeInput.getNonZeroLenString(in, "What would you like to add?"));
                    InsertAtLocation(in);
                    break;
                case "P": // print list

                    /*System.out.println();
                    for (String i : myArray){
                        System.out.println(i);
                    }
                    System.out.println();*/
                    PrintList();
                    break;
                case "Q": // quit program
                    userQuit = SafeInput.getYNConfirm(in, "Would you really like to quit?");

            } // end of switch
        } // end of do

        while (!userQuit);

    } // end of main

    public static void AddToList(Scanner in){
        myArray.addLast(SafeInput.getNonZeroLenString(in,"What do you want to add to the list?"));
    }

    public static void DeleteFromList(Scanner in){
        myArray.remove((SafeInput.getRangedInt(in,"Choice which item to remove", 1, myArray.size()))-1);
    }

    public static void InsertAtLocation(Scanner in){
        myArray.add((SafeInput.getRangedInt(in,"Where would you like to add an item?", 1, myArray.size())-1),SafeInput.getNonZeroLenString(in, "What would you like to add?"));
    }

    public static void PrintList(){
        System.out.println();
        for (String i : myArray){
            System.out.println(i);
        }
        System.out.println();
    }


}
