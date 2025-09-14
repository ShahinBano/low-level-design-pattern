package org.example.BehaviouralPattern.MementoPattern;
//Memento Cass : Stores the internal state of the Text
public class EditorMemento {
    private  final String content;

    public EditorMemento(String content) {
        this.content = content;
    }
    public String getContent(){
        return content;
    }
}
