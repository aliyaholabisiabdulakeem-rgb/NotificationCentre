import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] messagesOPtion = {
                "SMS",
                "Email",
                "Push notification"
        };
        System.out.print(messagesOPtion);

        Scanner input = new Scanner(System.in);
        int choice = 0;
        System.out.println("Enter a message option: ");
        choice = input.nextInt();

        System.out.println("Welcome to " + choice);

    }

}