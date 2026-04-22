package org.example;

import java.util.UUID;

public class LibraryItem implements Borrowable{
    private UUID id;
    private String title;
    private int publicationYear;
    private int numberOfPages;
    private boolean isBorrowed = false;
    public UUID getID(){
        return id;
    }
    public String getTitle(){
        return title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    protected LibraryItem(UUID id, String title, int publicationYear, int numberOfPages){
        if (title.equals("")) {
            throw new IllegalArgumentException("Invalid title");
        }
        if (publicationYear<0||publicationYear>2026) throw new IllegalArgumentException("Invalid publication year");
        if (numberOfPages<1) throw new IllegalArgumentException("Invalid number of pages");
        this.id = id;
        this.title = title;
        this.publicationYear = publicationYear;
        this.numberOfPages = numberOfPages;
    }
    public void borrow(Member member) throws ItemAlreadyLoanedException, MemberInactiveException{
        if (isBorrowed) throw new ItemAlreadyLoanedException("The item has already been borrowed");
        if (!member.isActive()) throw new MemberInactiveException("The member is inactive");
        isBorrowed=true;
    }
    @Override
    public boolean isAvailable(Member member){
        if (!member.isActive()) return false;
        if (isBorrowed) return false;
        return true;
    }
    @Override
    public String toString(){
        return "LibraryItem{id="+getID()+"; title="+getTitle()+"; publicationYear="+getPublicationYear()+"; numberOfPages="+getNumberOfPages()+"; isBorrowed="+isBorrowed()+"}";
    }
}
