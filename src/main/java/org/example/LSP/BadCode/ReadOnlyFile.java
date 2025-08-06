package org.example.LSP.BadCode;

public class ReadOnlyFile extends  File{
    public void write(){
        throw  new UnsupportedOperationException("can't write to readonly file");
    }
}
