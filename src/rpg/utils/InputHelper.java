package rpg.utils;
import java.util.Scanner;

public class InputHelper {
    private static Scanner sc = new Scanner(System.in);

    public static int getInt() {
        int value = 0;

        try{
            value = sc.nextInt();
        } catch(Exception e){
            System.out.println("Invalid input");
        } finally {
            sc.nextLine();
        }
        return value;
    }

    public static String getString() {
        return sc.nextLine();
    }
}
