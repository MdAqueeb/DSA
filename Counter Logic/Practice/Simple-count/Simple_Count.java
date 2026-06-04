
// I can still improve coding style by using Functional pattern(Streams) and bit manupulation.
// but optimal completey is time(O(n)) and space(O(1))
public class Simple_Count {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int count = countEvenNumbers(arr);
        System.out.println("Count of even numbers: " + count);
    }

    public static int countEvenNumbers(int[] arr) {
        int count = 0;
        for (int num : arr) { // here i improve coding style normal for loop to for each loop
            count = (num % 2 == 0) ? count + 1 : count; // here i improve coding style normal if else to ternary operator
        }
        return count;
    }

    public static int positiveCount(int[] arr) {
        int count = 0;
        for (int num : arr) {
            count = (num > 0) ? count + 1 : count;
        }
        return count;
    }

    public static int countVowels(String str) {
        int count = 0;
        for (char ch : str.toCharArray()) {
            count = (isVowel(ch)) ? count + 1 : count;
        }
        return count;
    }

    private static boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
               ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U';
    }

    public static int countElementGreaterThanHundred(int[] arr) {
        int count = 0;
        for (int num : arr) {
            count = (num > 100) ? count + 1 : count;
        }
        return count;
    }

    public static int countLowercaseLetters(String str){
        int count = 0;
        for(char ch : str.toCharArray()){
            count = (ch >= 'a' && ch <= 'z') ? count + 1 : count;
        }
        return count;
    }
}