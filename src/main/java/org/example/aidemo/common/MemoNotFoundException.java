package org.example.aidemo.common;

public class MemoNotFoundException extends RuntimeException{
    public MemoNotFoundException(String message)
    {
        super(message);
    }

}
