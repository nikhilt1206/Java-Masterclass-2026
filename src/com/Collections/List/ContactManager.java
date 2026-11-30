package com.Collections.List;

import java.util.ArrayList;
import java.util.List;

public class ContactManager {
    private List<Contact> contactList;

    public ContactManager() {
        contactList = new ArrayList<Contact>();
    }

    public void addContact(Contact contactToAdd){
        if(contactList.add(contactToAdd)){
            System.out.println("Contact added Successfully!!");
        }
        else{
            System.err.println("Oops Something went wrong!!");
        }
    }

    public void showAllContacts(){

    }
}
