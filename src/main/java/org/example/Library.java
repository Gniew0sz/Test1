package org.example;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import java.util.UUID;

public class Library {
    private List<LibraryItem> libraryItems;
    private List<Member> members;
    private List<Loan> loans;

    public Library(){
        libraryItems = new ArrayList<>();
        members = new ArrayList<>();
        loans = new ArrayList<>();
    }
    public void addItem(LibraryItem item){
        libraryItems.add(item);
    }
    public void registerMember(Member member){
        members.add(member);
    }
    public void addLoan(LibraryItem item, Member member, int numberOfDays){
        try {
            loans.add(new Loan(item, member, LocalDate.now(), numberOfDays));

            System.out.println("Loan succesful! The list of all loans now is as follows: ");
            for (Loan loan1 : loans
            ) {
                System.out.println(loan1.getItem().getTitle() + ", " + loan1.getMember().getFullName() +
                        ", " + loan1.getLoanDate() + ", " + loan1.getLoanDays());

            }
        } catch (Exception e){
            System.out.println(e.getMessage());
        } finally {
            System.out.println();
        }
    }
    public LibraryItem getItem(UUID id){
        for (LibraryItem item: libraryItems) {
            if(item.getID()==id) return item;
        }
        return null;
    }
    @Override
    public String toString(){
        return "Library{libraryItems="+libraryItems.size()+"; loans="+loans.size()+"; members="+members.size()+"}";
    }
    public void printMembersByItems(){
        loans.stream().map(l -> l.getMember().getFullName()).distinct().forEach(System.out::println);
    }
}
