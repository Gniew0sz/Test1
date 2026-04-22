package org.example;

import java.time.LocalDate;

public class Loan {
    private LibraryItem item;
    private Member member;
    private LocalDate loanDate;
    private int days;

    public LocalDate getLoanDate(){
        return loanDate;
    }
    public int getLoanDays(){
        return days;
    }

    public Member getMember() {
        return member;
    }

    public LibraryItem getItem() {
        return item;
    }

    public Loan(LibraryItem item, Member member, LocalDate date, int days) throws ItemAlreadyLoanedException, MemberInactiveException{
        if(days<1) throw new IllegalArgumentException("Invalid number of days");
        this.days = days;
        this.item = item;
        this.member = member;
        this.loanDate = date;


            item.borrow(member);

    }

    public void printInformation(){
        System.out.println(member.getFullName() + " borrowed " + item.getTitle() + " for " + days + "days");
    }
    @Override
    public String toString(){
        return "Loan{item="+item+"; member="+member+"; loanDate="+loanDate+"; days="+days+"}";
    }
}
