package com.Collections.List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListMethods {
    public static void main(String[] args){
        LinkedList<String> namesList = new LinkedList<String>();

        //Add element to the linked list
        namesList.add("Katrina");
        namesList.add("Alia");
        namesList.add("Deepika");
        namesList.add("Kareena");
        namesList.add(null);
        namesList.add("Katrina");
        System.out.println(namesList);

        //Insert the element at a particular index in the Linked List - very fast operation
        namesList.add(1,"Ranbir");
        System.out.println(namesList);

        //Remove the element from the Linked List
        String data = namesList.remove(); //removes the head of the linked list and returns the data
        System.out.println(data);
        System.out.println(namesList);

        //Remove element from a particular index
        String data2 = namesList.remove(1);//removes the element from the linked list and returns the data
        System.out.println(data2);
        System.out.println(namesList);

        //Remove using object
        namesList.remove("Kareena"); //returns true or false and removes the first occurrence of the object
        System.out.println(namesList);

        //To retrieve the data from the Linked List
        System.out.println(namesList.get(3));

        //Update
        namesList.set(2,"Nikhil"); //returns old value back
        System.out.println(namesList);

        //Check whether the element is present in the linked list or not
        boolean status = namesList.contains("Nikhil");
        System.out.println(status);

        ArrayList<String> al = new ArrayList<String>();
        al.add("Rola");
        al.add("Simmi");
        al.add("Roshni");
        al.add("Hemant");
        al.add("Sudeep");
        //adding all elements from the arraylist to Linked list
        namesList.addAll(al); //returns boolean
        System.out.println(namesList);

        System.out.println(namesList.size());

        //clear the linked list
        //namesList.clear();
        System.out.println(namesList);

        //Iteration/Traversal
        for(int index=0;index<namesList.size();index++){
            System.out.println(namesList.get(index));
        }

        for(String names : namesList){
            System.out.println(names);
        }

        Iterator<String> dataIterator = namesList.iterator();
        while(dataIterator.hasNext()){
            String data3 = dataIterator.next();
            System.out.println(data3);
        }

        namesList.forEach(x->System.out.println(x));
        namesList.forEach(System.out::println);
    }
}
