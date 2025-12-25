/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.cherlan.todolist;

import java.util.Scanner;

/**
 *
 * @author Lukas
 */
public class To_do_list {
    public static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Hello, do you wanna check your Today To Do's? [y/n]");
        char c1 = getInput();

        if (c1 == 'y') {
            System.out.println("Read [r] or write [w]");
            char c2 = getInput();
            MyFileProcessor FileReader = new MyFileProcessor("to_do_list.txt");
            switch (c2) {
                case 'w' -> FileReader.write_file();
                case 'r' -> FileReader.read_file();
                default -> System.out.println("Could not understand");
            }
        } else {
            System.out.println("Have a nice day!");
        }
    }

    static char getInput() {
            try {
                return SCANNER.nextLine().toLowerCase().charAt(0);
            } catch (Exception e) {
                System.out.println("Could not read your answer");
                return 'n';
            }
        }
}
