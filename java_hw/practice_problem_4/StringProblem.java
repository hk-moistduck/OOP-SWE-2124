import java.util.Scanner;

public class StringProblem {
    
    // problem 1
    public static String reverseString(String string){
        StringBuilder reversed = new StringBuilder();

        for(int i = string.length() - 1; i >= 0; i--){
            reversed.append(string.charAt(i));
        }

        return reversed.toString();
    }

    // problem 2
    public static boolean isPalindrome(String str){
        String string = str.toLowerCase();

        int left = 0, right = string.length() - 1;
        while(left <= right){
            if(string.charAt(left) != string.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // problem 3
    public static int countOccurence(String string, char c){
        int count = 0;
        for(int i = 0; i < string.length(); i++){
            if(string.charAt(i) == c){
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string to reverse: ");
        String str1 = scanner.nextLine();
        System.out.println("Reversed String: " + reverseString(str1));

        System.out.print("Enter a word to check if it's a palinedrome: ");
        String str2 = scanner.nextLine();

        boolean f = isPalindrome(str2);
        if(f){
            System.out.println(str2 + " IS a palinedrome");
        }
        else{
            System.out.println(str2 + " is NOT a palinedrome");
        }

        System.out.print("enter a sentence: ");
        String str3 = scanner.nextLine();

        System.out.print("enter a character to count: ");
        char target = scanner.next().charAt(0);

        System.out.println("occurrence count of '" + target+ "' " + countOccurence(str3, target));

        scanner.close();
    }
}
