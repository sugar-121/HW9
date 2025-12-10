package service;

import entity.Contact;
import repository.ContactsRepository;

import java.util.*;

public class ContactManager {
    private Contact contact;
    private Map<String, List<String>> contactList = new HashMap<>();
    private Set<String> names = new HashSet<>();
    private Set<String> numbers = new HashSet<>();
    public ContactsRepository contactsRepository = new ContactsRepository();


    public boolean addContact(Contact contact , boolean flag) {
        if (!flag){
            if (numbers.add(contact.getNumber())) {
                if (names.add(contact.getName())) {
                    contactList.put(contact.getName(), new ArrayList<>(List.of(contact.getNumber())));
                    return true;
                } else {
                    contactList.get(contact.getName()).add(contact.getNumber());
                    contactList.put(contact.getName(), contactList.get(contact.getName()));
                    return true;
                }
            } else {
                System.out.println("Repeated number!");
                return false;
            }
        }else {
            return contactsRepository.add(contact);
        }
    }

    public void editContact(Contact contact, String newNumber) {
        boolean flag = false;
        if (numbers.add(newNumber)) {
            if (contactList.containsKey(contact.getName())) {
                int count = 0;
                for (String s : contactList.get(contact.getName())) {
                    if (s.equals(contact.getNumber())) {
                        break;
                    } else {
                        count++;
                    }
                }
                if (count < contactList.get(contact.getName()).size()) {
                    contactList.get(contact.getName()).set(count, newNumber);
                    numbers.remove(contact.getNumber());
                    flag = true;
                } else {
                    System.out.println("This contact doesnt have that number!");
                }
            } else {
                System.out.println("Such name doesnt exist");
            }
        } else {
            System.out.println("Repeated number!");
        }
        if (!flag) {
            numbers.remove(newNumber);
        }
    }

    public void showContacts() {
        System.out.println(contactList);
    }

    public void searchByName(String chars) {
        for (Map.Entry<String, List<String>> contact : contactList.entrySet()) {
            if (contact.getKey().contains(chars)) {

            }
        }
    }


}
