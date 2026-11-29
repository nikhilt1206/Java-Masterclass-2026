package com.Collections.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ArrayVsArrayList {
    public static void main(String[] args){
        int[] numbers = new int[5]; //Array creation
        //<E> - type - not primitive, object type (Non-Primitive)
        //Integer - wrapper class
        ArrayList<Integer> al =  new ArrayList<Integer>(); //Resizeable Array - ArrayList of Integer
        numbers[0]=10;
        numbers[1]=20;
        numbers[2]=30;
        numbers[3]=40;
        numbers[4]=50;
        //numbers[10]=100; - Array index out of bounds exception - size is fixed

        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        al.add(30);

        //all the elements in the ArrayList will be stored in order
        System.out.println(Arrays.toString(numbers));
        System.out.println(al);
        System.out.println(numbers[4]);
        System.out.println(al.get(4));
        al.add(1,55); //55 will be added between 10 and 20
        System.out.println(al);
        al.remove(0);
        System.out.println(al);
        System.out.println(al.get(0));
        al.set(0,88);
        System.out.println(al);
        al.remove(4);
        System.out.println(al); // 50 removed
        //al.remove(new Integer(40)); //DEPRECIATED SINCE VERSION 9
        //al.remove(40); //index out of bound - 40 is treated as index not an integer object
        System.out.println(al);
        System.out.println(al.isEmpty());
        //indexOf() method
        int index = al.indexOf(30);
        System.out.println(index);
        //lastIndexOF() method
        int lastIndex = al.lastIndexOf(30);
        System.out.println(lastIndex);
        //Sorting
        Collections.sort(al);
        System.out.println(al);
        //reverse
        Collections.reverse(al);
        System.out.println(al);
    }
}
