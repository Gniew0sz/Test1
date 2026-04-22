package org.example;

import java.util.UUID;

public class ComicBook extends LibraryItem{
    private String illustrator;
    public ComicBook(UUID id, String title, int publicationYear, int numberOfPages, String illustrator){
        super(id,title,publicationYear,numberOfPages);
        if (illustrator.equals("")) {
            throw new IllegalArgumentException("Invalid illustrator");
        }
        this.illustrator = illustrator;

    }
    @Override
    public String toString(){
        return "ComicBook{id="+getID()+"; title="+getTitle()+"; publicationYear="+getPublicationYear()+"; numberOfPages="+getNumberOfPages()+"; illustrator="+illustrator+"; isBorrowed="+isBorrowed()+"}";
    }
}
