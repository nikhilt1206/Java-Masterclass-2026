package com.Collections.List;

import java.util.LinkedList;

public class LinkedListMethods2 {
    public static void main(String[] args){
        LinkedList<String> namesList = new LinkedList<String>();
        namesList.add("Katrina");
        namesList.add("Alia");
        namesList.add("Deepika");
        namesList.add("Kareena");
        namesList.add("Nikhil");
        namesList.add("Komal");
        System.out.println(namesList);

        //Methods comes from the Dequeue Interface
        namesList.addFirst("Ashu"); //adds the element at the head of the linked list & returns void
        System.out.println(namesList);
        namesList.addLast("Sudha"); //adds the element at the last (tail) of the linked list & returns void
        //Works similar to .add() method - to append an element
        System.out.println(namesList);

        //remove element from head
        String data = namesList.removeFirst(); //returns the removed element
        System.out.println(data);
        System.out.println(namesList);
        //remove element from last
        String data1= namesList.removeLast(); //returns the removed element
        System.out.println(data1);
        System.out.println(namesList);

        //to retrieve element
        System.out.println(namesList.getFirst()); //prints the element at the head
        System.out.println(namesList.getLast()); //prints the element at the tail

        System.out.println(namesList.offerFirst("Padma"));//Inserts the specified element at the front of this list
        //returns boolean
        System.out.println(namesList);
        System.out.println(namesList.offerLast("Padma"));//Inserts the specified element at the front of this list
        System.out.println(namesList);

        //remove
        String result = namesList.pollFirst();
        //Retrieves and removes the first element of this list, or returns null if this list is empty.
        System.out.println(result);
        System.out.println(namesList);
        String result1 = namesList.pollLast();
        //Retrieves and removes the last element of this list, or returns null if this list is empty.
        System.out.println(result1);
        System.out.println(namesList);

        //Retrieves, but does not remove, the first element of this list, or returns null if this list is empty.
        String result2 = namesList.peekFirst();
        System.out.println(result2);
        System.out.println(namesList);
        //Retrieves, but does not remove, the last element of this list, or returns null if this list is empty.
        String result3 = namesList.peekLast();
        System.out.println(result3);
        System.out.println(namesList);
        //Polling - retrieve and removes element but Peeking - Retrieves only (no removal)

        namesList.push("PUSH");
        //Pushes an element onto the stack represented by this list. In other words, inserts the element at the front of this list.
        System.out.println(namesList);
        String result4 = namesList.pop(); //nothing returned
        //Pops an element from the stack represented by this list. In other words, removes and returns the first element of this list.
        System.out.println(namesList);
    }
}
