package timus;

import java.util.Scanner;

public class Task1585 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        int emperor = 0, little = 0, macaroni = 0;

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            if (line.equals("Emperor Penguin")) {
                emperor++;
            } else if (line.equals("Little Penguin")) {
                little++;
            } else if (line.equals("Macaroni Penguin")) {
                macaroni++;
            }
        }

        if (emperor > little && emperor > macaroni) {
            System.out.println("Emperor Penguin");
        } else if (little > emperor && little > macaroni) {
            System.out.println("Little Penguin");
        } else {
            System.out.println("Macaroni Penguin");
        }
    }
}