package org.example;

import java.util.UUID;

public class Magazine extends LibraryItem{
    private int issueNumber;
    public Magazine(UUID id, String title, int publicationYear, int numberOfPages, int issueNumber){
        super(id,title,publicationYear,numberOfPages);
        if (issueNumber<0) {
            throw new IllegalArgumentException("Invalid issue number");
        }
        this.issueNumber = issueNumber;

    }
    @Override
    public String toString(){
        return "Magazine{id="+getID()+"; title="+getTitle()+"; publicationYear="+getPublicationYear()+"; numberOfPages="+getNumberOfPages()+"; issueNumber="+issueNumber+"; isBorrowed="+isBorrowed()+"}";
    }
}
