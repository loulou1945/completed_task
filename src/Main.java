//Напишите программу, которая проверяет, является ли строка
//палиндромом

public class Main {
    public static void main(String[] args) {
        System.out.println(isPalindrome("Hello")); //false
        System.out.println(isPalindrome("AsdSa")); //true
    }

    public static boolean isPalindrome(String str) {
        str = str.toLowerCase();

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}