import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Final Project
 *
 * @author Telfort, Pierre
 *
 * @created 2 Oct 2025
 *
 * @summary This program will simulate
 * demand paging in Operating system.
 */

public class PagingApp {
    private static final Scanner scanObj = new Scanner(System.in);                                                /* variable for scanner obj. */
    private static final ArrayList<Integer> pageTable = new ArrayList<>();                                        /* variable for current pages saved. */
    private static final ArrayList<ArrayList<String>> virtualMemory = new ArrayList<>();                          /* variable representing virtual memory. */
    private static final ArrayList<String> faultsList = new ArrayList<>();                                        /* variable for page faults. */
    private static final ArrayList<String> evictedPageList = new ArrayList<>();                                   /* variable for victim pages. */
    private static int physicalFrames;                                                                            /* variable for number of frames. */
    private static int[] refString = null;                                                                        /* variable for reference string. */
    private static boolean isNewAlgo = false;                                                                     /* variable for new algorithm check. */
    private static boolean exit = false;                                                                          /* variable for exit check. */

    public static void main(String[] args) {
        runPagingApp();
        scanObj.close();                                                                                          /* close scan obj. */
    } // end of main method

    private static void runPagingApp() {
        do {
            getUserInput();
            if (exit) {
                break;
            }

            int i = 0;
            while (i < refString.length) {
                System.out.println("""
                        
                        Press enter to continue
                        step by step
                        or press any keys to quit.""");
                if (!scanObj.nextLine().isEmpty()) {
                    break;
                }

                if (pageTable.size() < physicalFrames
                        && !pageTable.contains(refString[i])) {
                    pageTable.add(refString[i]);                                                                  /* vertical list of pages currently saved. */

                    ArrayList<String> physicalFrame = new ArrayList<>();                                          /* Each frame is placed in row and represented by an ArrayList. */
                    if (i != 0) {
                        int j = 0;
                        while (j < i) {
                            physicalFrame.add(" ");
                            j++;
                        }
                    }
                    physicalFrame.add(Integer.toString(refString[i]));
                    virtualMemory.add(physicalFrame);
                    evictedPageList.add(" ");
                    faultsList.add("F");

                } else if (pageTable.size() == physicalFrames
                        && !pageTable.contains(refString[i])) {                                                    /* Will run paging algorithm to fill in page table. */
                    if (isNewAlgo) {
                        executeNewAlgo(i);
                    } else {
                        executeOptAlgo(i);
                    }
                    faultsList.add("F");                                                                           /* Whenever there is a fault. Add letter "F". */
                } else {                                                                                           /* Whenever there is a hit. Add blank space. */
                    evictedPageList.add(" ");
                    faultsList.add(" ");
                }
                normalizeArray(i);
                displayResult();
                i++;
            }
            // Once the app is done running an algorithm it should clear all tables.
            pageTable.clear();
            virtualMemory.clear();
            faultsList.clear();
            evictedPageList.clear();
        } while (true);
    }

    /**
     * This method will
     * display a menu to the user.
     */
    private static void displayMenu() {
        String menu = """
                
                Main menu
                0 - Exit
                1 - Input N
                2 - Input the reference string
                3 - Simulate the OPT algorithm
                4 - Simulate the New algorithm
                """;

        System.out.print(menu);
    } // end of menu method

    /**
     * The method below will prompt
     * the user to enter the
     * number of physical frames.
     * It should only be a number
     * between 2-8. If it's not
     * an error message will be displayed.
     */
    private static void setN(){
        int numFrames = 0;
        System.out.print("Enter the number of physical frames: ");
        while(!(numFrames >= 2 && numFrames <= 8)) {
            try{
                numFrames = Integer.parseInt(scanObj.nextLine());
                if(numFrames < 2 || numFrames > 8){
                    System.err.print("\nError: Out of range, enter numbers 2-8: ");
                }
            } catch(NumberFormatException nfe){
                System.err.print("\nInvalid data type.\nEnter a number between 2-8: ");
            }
        }
        physicalFrames = numFrames;
    }

    /**
     * The method below will
     * display a menu to user.
     * Once the user makes his
     * choice, the app will
     * perform an operation.
     */
    private static void getUserInput(){
        while(true){
            try {
                displayMenu();
                System.out.print("\nSelect option: ");
                int userInput = Integer.parseInt(scanObj.nextLine());
                switch (userInput) {
                    case 0:
                        exit = true;
                        return;
                    case 1:
                        setN();
                        break;
                    case 2:
                        checkFrames();
                        setRefString();
                        break;
                    case 3:
                        checkFrames();
                        checkRefString();
                        isNewAlgo = false;
                        return;
                    case 4:
                        checkFrames();
                        checkRefString();
                        isNewAlgo = true;
                        return;
                    default:
                        System.err.println("Invalid input, " +
                                "select only options from menu list");
                        break;
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid input." +
                        "\nPlease try again.");
            }

        }
    }

    /**
     * The method below will
     * check whether the number of
     * physical frames is already set.
     * If not it will prompt the user
     * to enter the number of frames.
     */
    private static void checkFrames(){
        if (physicalFrames == 0) {
            System.out.println("\nFirst enter a number for physical frames.");
            setN();
        }
    } // end of verify physical frames method

    /**
     * This method will check whether the
     * reference string is set. If not, it
     * will prompt the user to do it.
     */
    private static void checkRefString(){
        if (refString == null){
            System.out.print("\nEnter a reference string before executing the algorithm.");
            setRefString();
        }
    } // end of verify ref string method

    /**
     * The method below will prompt
     * the user to enter the reference
     * string. The string should contain
     * numbers only, if there is any other
     * characters it will display an error message.
     */
    private static void setRefString(){
        System.out.print("\nEnter the reference string: ");
        while(true){
            try{
                String[] userRefString = scanObj.nextLine().split("");
                for(String s : userRefString){
                    if (s.matches(".*[a-zA-Z].*")) {
                        System.err.print("""
                            
                            Error. \
                            The string cannot
                            contains any letters. 
                            Please enter reference string: """);
                        break;
                    } else if(userRefString.length < physicalFrames || userRefString.length > 20) {
                        System.err.print("""
                            
                            Error. \
                            The string has to be equal to
                            the number of physical frames and less than 20 characters.
                            Please enter reference string: """);
                        break;
                    }
                    else {
                        int[] intRefString = new int[userRefString.length];
                        for(int i = 0; i < userRefString.length; i++){
                            intRefString[i] = Integer.parseInt(userRefString[i]);
                        }
                        refString = intRefString;
                        return;
                    }
                }
            } catch(NumberFormatException nfe){
                System.err.print("\nInvalid data type. Enter only numbers: ");
            }
        }
    }

    /**
     * The method below takes a
     * @param index then check
     * if the character at this
     * index is eligible for
     * removal. If true, it will
     * be removed from page table.
     */
    private static void executeOptAlgo(int index){
        ArrayList<Integer> removalList = new ArrayList<>(pageTable);                                               /* Create a removal list where page numbers are removed. */
        int victimFrame = -1;

        int k = index;
        while (k < refString.length) {
            if(removalList.size() == 1){                                                                            /* If removal list length is 1 we have singled out the victim frame. */
                victimFrame = removalList.getFirst();
                break;
            }
            if(removalList.contains(refString[k])){
                removalList.remove((Integer) refString[k]);
            }
            k++;
        }
        if(victimFrame != -1){
            displayPageFaults(victimFrame, index);
        } else  {
            displayPageFaults(removalList.getFirst(), index);
        }
    }

    /**
     * The method below takes 2 parameters
     * @param victimFrame
     * @param index
     * then check current index
     * and replace it with the new page.
     * It will select the corresponding frame
     * with the corresponding index then
     * add the page to the physical frame list
     */
    private static void displayPageFaults(int victimFrame, int index){
        evictedPageList.add(Integer.toString(victimFrame));
        int removalIndex = pageTable.indexOf(victimFrame);                                                          /* Check index in current column. */
        pageTable.remove(removalIndex);
        pageTable.add(removalIndex, refString[index]);
        virtualMemory.get(removalIndex).add(Integer.toString(refString[index]));
    }

    /**
     * The method below takes a
     * @param index then check
     * if the character at this
     * index is eligible for
     * removal. If true, it will
     * be removed from page table.
     */
    private static void executeNewAlgo(int index){
        ArrayList<Integer> removalList = new ArrayList<>(pageTable);
        int victimFrame = -1;

        int k = index;
        while (k >= 0) {                                                                                            /* start at the current index and look backward. */
            if(removalList.contains(refString[k])
                    && removalList.size() ==2){
                victimFrame = refString[k];                                                                         /* second least recently used. */
                break;
            } else if(removalList.contains(refString[k])) {
                removalList.remove((Integer) refString[k]);
            }
            k--;
        }

        if(victimFrame != -1){
            displayPageFaults(victimFrame, index);
        } else {
            displayPageFaults(removalList.getFirst(), index);
        }
    }

    /**
     * The method below will
     * display the page table
     */
    private static void displayResult(){
        printLine();
        printStringReference();
        printLine();
        int i = 0;
        while (i < virtualMemory.size()) {
            printFrameNumber(i);
            i++;
        }
        printLine();
        printPageFaults();
        printEvictedPages();
        printLine();
    }

    /**
     * The method below will print
     * a dashed line
     */
    private static void printLine(){
        int i = 0;
        while (i < (18 + ((refString.length ) * 4))) {
            System.out.print("-");
            i++;
        }
        System.out.println();
    }

    /**
     * The method below will
     * display the reference string
     */
    private static void printStringReference(){
        System.out.print("|Reference String | ");
        for (int digit : refString){
            System.out.print(digit + " | ");
        }
        System.out.println();
    }

    /**
     * The method below takes one parameter
     * @param frameNumber
     * then display each frame with their pages.
     */
    private static void printFrameNumber(int frameNumber){
        System.out.print("|Physical frame " + frameNumber + " | ");
        for (String physicalFrame : virtualMemory.get(frameNumber)){
            System.out.print(physicalFrame + " | ");
        }
        System.out.println();
    }

    /**
     * The method below takes one parameter
     * @param currentIndex
     * then try to normalize the page table
     * then display the data
     */
    private static void normalizeArray(int currentIndex){
        for (ArrayList<String> temp : virtualMemory) {
            if (temp.size() < currentIndex + 1) {
                String lastElement = temp.getLast();
                temp.add(lastElement);
            }
        }
    }

    /**
     * The method below will
     * display the fault list
     * once found by the algorithms
     */
    private static void printPageFaults(){
        System.out.print("|   Page Faults   | ");
        for(String fault: faultsList){
            System.out.printf(fault + " | ");
        }
        System.out.println();
    }

    /**
     * The method below will
     * display the victim list
     * once found by the algorithm
     */
    private static void printEvictedPages(){
        System.out.print("|  Victim Pages   | ");
        for(String evictedPage : evictedPageList){
            System.out.print(evictedPage + " | ");
        }
        System.out.println();
    }

} // end of Paging app