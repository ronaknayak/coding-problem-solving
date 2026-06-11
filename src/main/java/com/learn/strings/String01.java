package com.learn.strings;

public class String01 {

    public static void main(String[] args) {
        String01 string = new String01();

        String reversedStr = string.reverseString("yadnom");
        System.out.println("Reverse String: " + reversedStr);
    }

    public String reverseString(String inputStr) {
        char[] charArray = inputStr.toCharArray();
        char temp;
        int lastIndex = charArray.length - 1;

        for (int i = 0; i < lastIndex; i++, lastIndex--) {
            temp = charArray[i];
            charArray[i] = charArray[lastIndex];
            charArray[lastIndex] = temp;
        }

        return String.valueOf(charArray);
    }
}
