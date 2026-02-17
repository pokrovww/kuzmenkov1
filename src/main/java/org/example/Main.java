package org.example;

import java.util.Scanner;

public class Main {

    public static String getAgeCategory(int age) {
        if (age < 0) {
            return "Некорректный возраст";
        } else if (age < 18) {
            return "ребенок";
        } else if (age < 60) {
            return "взрослый";
        } else {
            return "пенсионер";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите возраст: ");
        int age = scanner.nextInt();

        System.out.println(getAgeCategory(age));

        scanner.close();
    }
}



