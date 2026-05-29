package util;

import java.util.Scanner;

public class InputHelper {
    private static Scanner sc = new Scanner(System.in);

    public static int getInt(String msg) {
        System.out.print(msg);
        int value = sc.nextInt();
        sc.nextLine(); // consume newline
        return value;
    }

    public static String getString(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }
}