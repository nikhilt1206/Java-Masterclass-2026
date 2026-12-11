package com.student.management.system.oop;

import com.student.management.system.student.management.StudentManager;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class RunnerLatestv2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        File dataFile = new File("student.ser");
        System.out.println("******************************STUDENT MANAGEMENT SYSTEM******************************");
        if (dataFile.exists()) {
            System.out.println("Backup found. Retrieving student data...");
            StudentManager.deserializeStudentData();;
        } else {
            System.out.println("Data not found!!Entering new data!!");
        }
        System.out.println("******************************MAIN MENU******************************");
        System.out.println("1. Enroll a new Student");
        System.out.println("2. Exit");
        System.out.println("Select an option");
        int option = scanner.nextInt();
        scanner.nextLine();
        switch(option){
            case 1 :
                StudentManager.enrollStudent(scanner);
                break;
            case 2 :
                System.out.println("Good Bye!!");
                System.exit(0);
        }
    }
}
