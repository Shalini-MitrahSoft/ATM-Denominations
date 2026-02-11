//package atmdenominations;
//
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Scanner;
//
//public class Atm {
//
//    private static int accountBalance = 100000;
//
//
//    public static Map<Integer, Integer> withdraw(int amount) throws InvalidAmountException, InsufficientBalanceException {
//
//        if ((amount <= 0) || (amount % 100 !=0)) {
//            throw new InvalidAmountException("Invalid request");
//        }
//        if (amount > accountBalance) {
//            throw new InsufficientBalanceException("Insufficient balance");
//        }
//
//
//        Map<Integer, Integer> denominations = new HashMap<>();
//        denominations.put(2000, 0);
//        denominations.put(500, 0);
//        denominations.put(200, 0);
//        denominations.put(100,0);
//
//        int d = amount;
//
//
//        for (int note : denominations.keySet()) {
//            int count = d / note;
//            if (count > 0) {
//                denominations.put(note, count);
//                d %= note;
//            }
//        }
//
//
//        accountBalance -= amount;
//
//
//        return denominations;
//    }
//
//    public static void main(String[] args) {
//
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter amount to withdraw: ");
//
//        int amount = scanner.nextInt();
//
//        try {
//
//            Map<Integer, Integer> notes = withdraw(amount);
//
//
//            System.out.println("Dispensed Notes:");
//            for (Map.Entry<Integer, Integer> entry : notes.entrySet()) {
//                if (entry.getValue() > 0) {
//                    System.out.println(entry.getKey() + " -> " + entry.getValue());
//                }
//            }
//
//
//
//            System.out.println("Remaining Balance: ₹" + accountBalance);
//
//
//        } catch (InvalidAmountException e) {
//
//            e.printStackTrace();
//
//        }catch(InsufficientBalanceException e){
//            e.printStackTrace();
//        }
//
//        scanner.close();
//    }
//}
//
//
//

//}
package atmdenominations;

import java.util.*;

public class Atm {

    private static int accountBalance = 100000;
    private static Map<Integer, Integer> denominations = new HashMap<>();
    static {
        denominations.put(2000, 10);
        denominations.put(500, 5);
        denominations.put(200, 5);
        denominations.put(100, 5);
    }

    public static Map<Integer, Integer> withdraw(int amount) throws InvalidAmountException, InsufficientBalanceException {

        if (amount <= 0 || amount % 100 != 0) {
            throw new InvalidAmountException("Amount must be positive and multiple of 100");
        }

        if (amount > accountBalance) {
            throw new InsufficientBalanceException("Insufficient account balance");
        }

        Map<Integer, Integer> map = new HashMap<>();
        int d = amount;

        for (Map.Entry<Integer, Integer> entry : denominations.entrySet()) {
            int key= entry.getKey();
            int values= entry.getValue();


            int notes = d / key;
            int result = Math.min(notes, values);

            if (result > 0) {
                map.put(key, result);
                d -= result * key;
            }
        }

        if (d != 0) {
            throw new InsufficientBalanceException("ATM does not have required denominations");
        }


        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int note = entry.getKey();
            denominations.put(note, denominations.get(note) - entry.getValue());
        }

        accountBalance -= amount;

        return map;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter amount to withdraw: ");
        int amount = scanner.nextInt();

        try {
            Map<Integer, Integer> notes = withdraw(amount);

            System.out.println("Dispensed Notes:");
            for (Map.Entry<Integer, Integer> entry : notes.entrySet()) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }

//            System.out.println("Remaining Balance: ₹" + accountBalance);

        } catch (InvalidAmountException e) {
//            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }catch (InsufficientBalanceException e){
            e.printStackTrace();
        }

        scanner.close();
    }
}
