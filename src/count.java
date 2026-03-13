import java.util.Scanner;

public class count {
    public static void main(String[] args) {
        String Passage = "Hello everyone ";
        Scanner input = new Scanner(System.in);
        char enter;
        int count = 0;
        System.out.print("Enter words need find :");
        enter = input.next().charAt(0);

        for (int i = 0; i < Passage.length(); i++) {
            if (enter == Passage.charAt(i)) {
                 count++;
            }
        }
        System.out.print("The number of characters appearing in the array is :" +count);
    }
}
