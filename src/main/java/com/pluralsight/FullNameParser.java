package com.pluralsight;
import java.util.*;
public class FullNameParser
{
    /* Displays string to user and method returns user input*/
    public static String promptForString(String output)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print(output);
        return scanner.nextLine().trim();

    }
    /* Takes full name of user and returns first, middle, or last name of string*/
    public static String parseName(String wholeName, int num) {
        String first = "";
        String middle = "";
        String last = "";

        int index = wholeName.indexOf(" ");
        first = wholeName.substring(0, index); // stores first name by storing substring of whole name. Starting from first letter until an empty space is found.

        String restOfName = wholeName.substring(index + 1).trim();
        index = restOfName.indexOf(" ");
        /* if there is a middle name, index will be more than or equal to 1 due to white space found between middle and last name.
        * if index is not greater or equal to 1, rest of string will be stored as last name.*/
        if (index >= 1){
            middle = restOfName.substring(0, index);
            last = restOfName.substring(index + 1).trim();
        }
        else{
            middle = "(None)";
            last = restOfName.substring(index + 1).trim();
        }
        /*Returns first, middle, or last name.*/
        String name;
        switch (num) {
            case 1:
                name = first;
                break;
            case 2:
                name = middle;
                break;
            case 3:
                name = last;
                break;
            default:
                name = "Error";
        }
        return name;
    }

    public static void main(String[] args)
    {
        String wholeName = promptForString("Please enter your name: ");
        System.out.println("First Name: " + parseName(wholeName, 1));
        System.out.println("Middle Name: " + parseName(wholeName, 2));
        System.out.println("Last Name: " + parseName(wholeName, 3));
    }
}
