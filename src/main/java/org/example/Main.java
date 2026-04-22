package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        UUID[] ids = new UUID[8];
        for (int i = 0; i<ids.length;i++){
            ids[i]=UUID.randomUUID();
        }
        List<LibraryItem> items = new ArrayList<>();
        List<Member> members = new ArrayList<>();
        items.add(new Book(ids[0], "Bible", 1967, 100, "Saint Mark"));
        items.add(new Magazine(ids[1], "Vogue", 2025, 35, 1233));
        items.add(new ComicBook(ids[2], "Batman and Robin", 1983, 45, "John Pork"));
        items.add(new Book(ids[3], "A Game of Thrones", 1991, 670, "George R. R. Martin"));
        items.add(new Magazine(ids[4], "The Times", 2025, 80, 2043));

        members.add(new Member(ids[5], "John Burrito", 34, true));
        members.add(new Member(ids[6], "John Taco", 67, false));
        members.add(new Member(ids[7], "John Beef", 18, true));

        Library library = new Library();
        for (LibraryItem item: items) {
            library.addItem(item);
        }
        for (Member member: members) {
            library.registerMember(member);
        }
        library.addLoan(items.get(0),members.get(0),14);
        library.addLoan(items.get(1),members.get(0),5);
        library.addLoan(items.get(2),members.get(2),28);
        library.addLoan(items.get(3),members.get(1),14); //MemberInactiveException
        library.addLoan(items.get(0),members.get(2),14); //ItemAlreadyLoanedException

        System.out.println("Exemplary toString() use: \n"+items.get(0));
        System.out.println("\nChecking whether item number 4 on the list is available for member number 3: "+items.get(3).isAvailable(members.get(2)));
        System.out.println("\nChecking whether item number 4 on the list is available for member number 2: "+items.get(3).isAvailable(members.get(1)));

        library.printMembersByItems();
    }
}