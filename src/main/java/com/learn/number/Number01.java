package com.learn.number;

public class Number01 {

    public static void main(String[] args) {

        Number01 number = new Number01();

        int reversedNum = number.reverseNumber(45678);
        System.out.println("Reverse Number: " + reversedNum);
    }

    public int reverseNumber(int inputNumber) {
        int reverseNum = 0;
        while (inputNumber > 0) {
            reverseNum = (inputNumber % 10) + (reverseNum * 10);
            inputNumber = inputNumber / 10;
        }
        return reverseNum;
    }
}
