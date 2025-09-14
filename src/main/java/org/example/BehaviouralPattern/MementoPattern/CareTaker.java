package org.example.BehaviouralPattern.MementoPattern;

import java.util.Stack;

//CareTaker Class : Manage mementos (snapshot of the TextEditor state)
public class CareTaker {
    private  final Stack<EditorMemento> history = new Stack<>();

    public void saveState(TextEditor editor){
        history.push(editor.save());
    }

    public void undo(TextEditor editor){
        if (!history.empty()){
            history.pop();
            editor.restore(history.peek());
        }
    }

}
