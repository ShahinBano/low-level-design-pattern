package org.example.TemplatePattern;

abstract class DataParser{
    //Template method difines steps of the algorithm

    public final void parse(){
        openFile();
        parseData();
        closeFile();
    }

    protected void closeFile() {
        System.out.println("Opening File");
    }

    protected abstract void parseData();

    protected void openFile() {
        System.out.println("Closing File");
    }
}

class CSVParserII extends DataParser{

    @Override
    protected void parseData() {
        System.out.println("Parsing CSV Data");
    }
}
class JSONParseII extends DataParser{

    @Override
    protected void parseData() {
        System.out.println("Parsing JSON Data");
    }
}



public class WithTemplatePattern {
    public static void main(String[] args) {
    DataParser csvParser = new CSVParserII();
    DataParser jsonParse = new JSONParseII();
    csvParser.parse();
    jsonParse.parse();
    }
}
