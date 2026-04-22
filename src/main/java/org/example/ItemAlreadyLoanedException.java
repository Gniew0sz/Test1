package org.example;

public class ItemAlreadyLoanedException extends Exception{
    public ItemAlreadyLoanedException(String message){
        super(message);
    }

}
