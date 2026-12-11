package com.student.management.system.student.management;

import com.student.management.system.oop.RegularStudent;
import com.student.management.system.oop.SportStudent;
import com.student.management.system.oop.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentManager {
    //Static methods
    public static void enrollStudent(Scanner scanner) {
        ArrayList<Student> studentList = new ArrayList<>();
        while (true) {
            System.out.println("Enter Student Name : ");
            String studentName = scanner.nextLine();
            System.out.println(studentName);
            System.out.println("Enter Student Age : ");
            int studentAge = scanner.nextInt();
            System.out.println(studentAge);
            scanner.nextLine();
            System.out.println("Enter Student Address : ");
            String studentAddress = scanner.nextLine();
            System.out.println(studentAddress);
            System.out.println("Enter Parents Contact Number : ");
            String parentContactNumber = scanner.nextLine();
            System.out.println(parentContactNumber);
            System.out.println("Enter Student Roll Number : ");
            int studentRollNumber = scanner.nextInt();
            System.out.println(studentRollNumber);
            scanner.nextLine();
            System.out.println("Enter Student Marks in Science : ");
            int marksObtainedInScience = scanner.nextInt();
            System.out.println(marksObtainedInScience);
            scanner.nextLine();
            System.out.println("Enter Student Marks in English : ");
            int marksObtainedInEnglish = scanner.nextInt();
            System.out.println(marksObtainedInEnglish);
            scanner.nextLine();
            System.out.println("Enter Student Marks in Maths : ");
            int marksObtainedInMaths = scanner.nextInt();
            System.out.println(marksObtainedInMaths);
            scanner.nextLine();

            System.out.println("Is the student a sport student? Yes or No");
            String isSportStudent = scanner.nextLine();
            if (isSportStudent.equalsIgnoreCase("yes")) {
                System.out.println("Enter Student score in Sports : ");
                int scoreInSports = scanner.nextInt();
                System.out.println(scoreInSports);
                scanner.nextLine();
                Student s2 = new SportStudent.SportStudentBuilder(studentName, studentAge, studentAddress, parentContactNumber)
                        .withSportsScore(scoreInSports)
                        .withRollNumber(studentRollNumber)
                        .withMarksObtainedInEnglish(marksObtainedInEnglish)
                        .withMarksObtainedInScience(marksObtainedInScience)
                        .withMarksObtainedInMaths(marksObtainedInMaths)
                        .build();
                //studentArray[index] = s2;
                studentList.add(s2);
                System.out.println(s2);
            } else if (isSportStudent.equalsIgnoreCase("no")) {
                Student s1 = new RegularStudent.RegularStudentBuilder(studentName, studentAge, studentAddress, parentContactNumber)
                        .withRollNumber(studentRollNumber)
                        .withMarksObtainedInEnglish(marksObtainedInEnglish)
                        .withMarksObtainedInScience(marksObtainedInScience)
                        .withMarksObtainedInMaths(marksObtainedInMaths)
                        .build();
                //studentArray[index] = s1;
                studentList.add(s1);
            } else {
                throw new IllegalArgumentException("Option to enter yes or no.....");
            }
            System.out.println("Student info added. Do you wish to add another student? (Yes/No)");
            String choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("NO")) {
                break;
            }
        }
        serializeStudentData(studentList);
    }

    public static void deserializeStudentData() {
        File serializedData = new File("student.ser");
        FileInputStream fis;
        ObjectInputStream ois;
        Student[] data = null; //Student Array is only for the backward compatibility
        ArrayList<Student> studentList = new ArrayList<Student>();
        try {
            fis = new FileInputStream(serializedData);
            ois = new ObjectInputStream(fis);
            Object obj = ois.readObject(); //reading the object
            if (obj instanceof Student[]) { //checking the type of the object? - instance of
                data = (Student[]) obj; //store it inside the array
                for (Student s : data) {
                    studentList.add(s); //storing inside the arraylist
                }
                serializeStudentData(studentList); //serializing the data...updating the ser file
            } else if (obj instanceof ArrayList<?>) { //? - wildcard - Dimension can be anything!
                for (Object o : (ArrayList<?>) obj) {
                    if (o instanceof Student) {
                        studentList.add((Student) o);//add it into the student list
                    }
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    public static void serializeStudentData(ArrayList<Student> studentList) {
        //Convert Student object to Byte stream - .ser or .dat file (BLOB files)
        File serializedData = new File("student.ser");
        //Deserialize first
        ArrayList<Student> oldStudentList = new ArrayList<Student>();
        FileInputStream fis;
        ObjectInputStream ois;
        try {
            fis = new FileInputStream(serializedData);
            ois = new ObjectInputStream(fis);
            Object obj = ois.readObject();
            if (obj instanceof ArrayList<?>) { //? - wildcard - Dimension can be anything!
                for (Object o : (ArrayList<?>) obj) {
                    if (o instanceof Student) {
                        oldStudentList.add((Student) o);//add it into the student list
                    }
                }
            }
        } catch (ClassNotFoundException | IOException e) {
            throw new RuntimeException(e);
        }
        //Add new arraylist to oldStudentData
        oldStudentList.addAll(studentList); //Appending the new list to the old list
        //Serialization
        FileOutputStream fos;
        try {
            fos = new FileOutputStream(serializedData);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(oldStudentList);
            System.out.println("Data stored successfully!!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
