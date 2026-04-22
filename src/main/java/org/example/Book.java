package org.example;

import java.util.UUID;

public class Book extends LibraryItem{
    private String author;
    public Book(UUID id, String title, int publicationYear, int numberOfPages, String author){
        super(id,title,publicationYear,numberOfPages);
        if (author.equals("")) {
            throw new IllegalArgumentException("Invalid author");
        }
        this.author = author;

    }
    @Override
    public String toString(){
        return "Book{id="+getID()+"; title="+getTitle()+"; publicationYear="+getPublicationYear()+"; numberOfPages="+getNumberOfPages()+"; author="+author+"; isBorrowed="+isBorrowed()+"}";
    }
}
