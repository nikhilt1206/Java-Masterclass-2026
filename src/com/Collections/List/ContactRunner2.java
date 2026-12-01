package com.Collections.List;

public class ContactRunner2 {
    public static void main(String[] args){
        ContactManager contactManager = new ContactManager();
        contactManager.addContact(new Contact("Nikhil","987612340"));
        contactManager.addContact(new Contact("Sunil","987642340"));
        contactManager.showAllContacts();
        //contactManager.searchContact("Nikhil");
        contactManager.searchContact("987642340");
        contactManager.updateContact("Nikhil",new Contact("Ritu","8796254309"));
        contactManager.showAllContacts();
        contactManager.removeContact("Ritu");
        contactManager.showAllContacts();
    }
}
