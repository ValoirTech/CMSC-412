/**
 * Homework 6
 *
 * @author Telfort, Pierre
 *
 * @created 20 Sep 2025
 *
 * @summary This program will perform
 * some file handling operations such as
 * display and delete file in a directory.
 */


import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class hw6 {
    private static Scanner sc = new Scanner(System.in);                                         // variable for scanner object
    private static Path path = null;                                                            // variable to save directory path
    private static File fileName = null;                                                        // variable to save file Name

    public static void main(String[] args) {
        int userInput = -2;                                                                    // variable to collect input from user

        /*
         * This loop will display the menu
         * get user input then perform a task
         * based on the user's choice.
         */

        do {
            displayMenu();
            try{
                userInput = Integer.parseInt(sc.nextLine());
                getUserInput(userInput);
            } catch (NumberFormatException e) {
                System.err.println("Please choose a number " +
                        "from the menu below\n");
            }
            
        } while (userInput != 0);

        sc.close();                                                                             // close scanner object
    } // end of main method

    /**
     * The method take a
     * @param temp flip
     * each bit in place then
     * @return the result
     */
    private static byte nibbleSwap(byte temp) {
        byte swappedByte = (byte) ((temp & 0x0F) << 4 | (temp & 0xF0) >> 4);
        return swappedByte;
    }//end of nibble swap method

    /**
     * The method below will attempt
     * to delete the file and
     * @throws Exception if
     * it cannot do it.
     */
    private static void deleteFile() throws Exception {
        fileName.delete();
        System.out.println(fileName.getName() + " has been deleted.");
    } //end of delete method

    /**
     * The method below takes
     * @param bytes then display
     * the content of a file as bytes.
     */
    private static void printByteArray(byte[] bytes) {
        int i = 1;
        while (i <= bytes.length) {
            System.out.printf("%02X ",  bytes[i-1]);
            if(i % 16 == 0){
                System.out.println();
            }
            i++;
        }
    }//end of print Byte Array method

    /**
     * The method below will
     * try to get the bytes
     * of a file or directory then
     * @return the result.
     */
    private static byte[] getFileBytes() {
        try {
            return Files.readAllBytes(Paths.get(fileName.getAbsolutePath()));
        } catch(IOException e) {
            System.err.println("whoops no bytes!");
        }
        return new byte[1];
    }//end of get file Bytes method

    /**
     * This method will take each bit
     * then flip them then return the result.
     */
    // todo: will need to fix this method to mirror data
    private static void mirrorData() {
        byte[] fileBytes = getFileBytes();
        byte[] mirrorBytes = new byte[fileBytes.length];

        for (int i = 0; i < fileBytes.length; i++) {
            byte temp = nibbleSwap(fileBytes[i]);
            mirrorBytes[i] = temp;
        }

        try(FileOutputStream result = new FileOutputStream(fileName)) {
            result.write(mirrorBytes);
        }catch(IOException e) {
            System.err.println("whoops there was an error while writing!");
        }
    }//end of mirror data method



    /**
     * This method will attempt to display
     * the content of a directory such as
     * subdirectories and files.
     */
    private static void displayDirectoryContent() {
        try {
            ArrayList<Path> directory = new ArrayList<>();
            ArrayList<Path> files = new ArrayList<>();
            Files.walk(path, 1).forEach(p -> {
                if (Files.isRegularFile(p)) {
                    files.add(p);
                } else {
                    directory.add(p);
                }
            });

            System.out.println("\nThe subdirectories in "
            + directory.get(0) + " are:");

            int i = 1;
            while (i < directory.size()) {
                System.out.println(directory.get(i));
                i++;
            }

            System.out.println("\nThe files are ");
            for(Path file : files) {
                System.out.println(file + ": " + Files.size(file) + " bytes");
            }
        }catch(IOException e) {
            System.err.println("whoops error while traversing directory!");
        }

    }//end of list directory method

    /**
     * This method will attempt to display
     * the content of file.
     */
    private static void displayFileContents() {
        System.out.println("current file contents: ");
        printByteArray(getFileBytes());
    } //end of list file method

    /**
     * This method will get the file name
     * then save it to the local variable
     * "filename" in the app.
     */
    private static void setFile() {
        System.out.print("Enter file name: ");
        do {
            fileName = new File(path.toFile(), sc.nextLine());
            if (!fileName.exists()) {
                System.err.print("\nFile does not exist, " +
                        "please try again with a valid file name\n" +
                        "Enter file name: ");
            }
        } while (fileName == null || !fileName.exists());

        System.out.println("Current file has been set to: " + fileName.getName());
    }

    /**
     * This method will get the absolute path
     * then save it to the local variable
     * "path" in the app.
     */
    private static void setPath() {
        do {
            System.out.print("Enter directory path: ");
            path = Paths.get(sc.nextLine());
            if (!Files.exists(path)) {
                System.err.print("\nPath not found, " +
                        "please try again with a valid path\n" +
                        "Enter Path: ");
            }
        } while (!Files.exists(path));
        System.out.println("The path has been set to " + path.toString());
    }//end of set path method

    /**
     * This method will check whether the path
     * provided is a valid one.
     */
    private static void verifyPath() {
        if(path == null){
            System.out.println("Enter a valid path to perform task ");
            setPath();
        }
    }//end of verify path method

    /**
     * This method will display a menu
     * to the user.
     */
    private static void displayMenu() {
        String menu = "\nMain menu\n" +
                "0 - Exit\n" +
                "1 - Select directory\n" +
                "2 - List directory content\n" +
                "3 - Display file\n" +
                "4 - Delete file\n" +
                "5 - Mirror reflect file\n";

        System.out.print(menu);
        System.out.print("\nPlease choose an option: ");
    }

    /**
     * The method will take a
     * @param userInput use it
     * to perform a task based on the
     * user's choice.
     */
    private static void getUserInput(int userInput) {

        try {
            switch (userInput) {
                case 0:
                    System.out.println("Thanks for using the application!");
                    break;
                case 1:
                    setPath();
                    break;
                case 2:
                    verifyPath();
                    displayDirectoryContent();
                    break;
                case 3:
                    verifyPath();
                    setFile();
                    displayFileContents();
                    break;
                case 4:
                    verifyPath();
                    setFile();
                    try {
                        deleteFile();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case 5:
                    verifyPath();
                    setFile();
                    mirrorData();
                    displayFileContents();
                    break;
                default:
                    System.err.println("Invalid choice. Try again.");
                    break;
            }

        }catch(NumberFormatException e){
            System.err.println("Invalid choice. Try again.");
        }
    }

} // end of class hw6