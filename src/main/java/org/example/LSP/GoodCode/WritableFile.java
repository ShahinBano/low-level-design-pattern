package org.example.LSP.GoodCode;

public class WritableFile extends ReadableFile implements Writable{
    @Override
    public void write() {
        System.out.println("Writing to file");
    }
}
