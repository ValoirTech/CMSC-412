/**
 * Project 1
 *
 * @author Telfort
 *
 * @created 2 Sep 2025
 *
 * @summary This program will check
 * whether a number is a vampire.
 */

import java.util.Arrays;

public class hw3 extends Thread {

    private int count;                                      // Quantity of vampire numbers found by a worker
    private final boolean low;                              // boolean for low range numbers

    public hw3(boolean low) {                               // construtor for low range numbers
        this.low = low;
    } // end of constructor

    public static void main(String[] args) {

        // create workers
        hw3 worker1 = new hw3(true);
        hw3 worker2 = new hw3(false);

        // set thread names
        worker1.setName("worker 1");
        worker2.setName("worker 2");

        // begin threads
        worker2.start();
        worker1.start();

        // wait for threads to finish
        try {
            worker1.join();
            worker2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("\nFound: " + (worker1.getCount() + worker2.getCount()) + " Vampire numbers");
        System.out.println("Worker 1 Vampire Number found: " + worker1.getCount());
        System.out.println("Worker 2 Vampire Number found: " + worker2.getCount());
    } // end of main

    /**
     * The method below override the
     * run method in the thread class
     * will check for vampire numbers
     * the low range and high range
     * then return the count
     */
    @Override
    public void run() {
        if  (low) {
            countLowRange();
        } else  {
            countHighRange();
        }
        countVampNumber();
    } // end of run method


    // return the amount of vampire numbers found
    public int getCount() {
        return this.count;
    } // end of get count method


    /**
     * check the lower range of 100,000 to 499,999
     * for vampire number
     */
    public void countLowRange() {
        long i = 100000;
        while (i <= 499999) {
            if (isVampire(i)) {
                System.out.println(Thread.currentThread().getName() + " found vampire number: " + i);
                count++;
            }
            i++;
        }
    } // end of count low method

    /**
     * check the higher range of 500,000 to 999,999
     * for vampire numbers
     */
    public void countHighRange() {
        long i = 500000;
        while (i < 1000000) {
            if (isVampire(i)) {
                System.out.println(Thread.currentThread().getName() + " found vampire number: " + i);
                count++;
            }
            i++;
        }
    } // end of count high method

    /**
     * The method below will count
     * the number of vampire number found
     */
    public void countVampNumber() {
        long i = 100000;
        while (i < 1000000) {
            if (isVampire(i)) {
                count++;
            }
            i++;
        }
    }


    /**
     * The method below takes a parameter
     * @param number then
     * @return whether the number is a
     * vampire number
     * the code is referenced from https://rosettacode.org/wiki/Vampire_number#Java
     */
    public boolean isVampire(long number) {
        long i = number;
        if ((numDigits(i) % 2) != 0) {
            i = i * 10 - 1;
        }

        long fang1 = 2;
        while (fang1 <= Math.sqrt(i) + 1) {
            if (i % fang1 == 0) {
                long fang2 = i / fang1;
                if (fangCheck(i, fang1, fang2) && fang1 <= fang2) {
                    return true;
                }
            }
            fang1++;
        }
        return false;
    } // end of check vampire method


    /***
     * The method below takes a paramter
     * @param num then
     * @return the length
     * as a string
     * this code is referenced from https://rosettacode.org/wiki/Vampire_number#Java
     */
    private static int numDigits(long num) {
        return Long.toString(Math.abs(num)).length();
    } // end of method number digits


    // this code is referenced from https://rosettacode.org/wiki/Vampire_number#Java
    private static boolean fangCheck(long orig, long fang1, long fang2) {
        if(Long.toString(fang1).endsWith("0") && Long.toString(fang2).endsWith("0")) {
            return false;
        }
        int origLen = numDigits(orig);

        if (numDigits(fang1) != origLen / 2 || numDigits(fang2) != origLen / 2) {
            return false;
        }

        byte[] origBytes = Long.toString(orig).getBytes();
        byte[] fangBytes = (Long.toString(fang1) + fang2).getBytes();
        Arrays.sort(origBytes);
        Arrays.sort(fangBytes);
        return Arrays.equals(origBytes, fangBytes);
    } // end of method fang check

} // end of homework 3