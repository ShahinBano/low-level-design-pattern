package org.example.BehaviouralPattern.CommandPattern;

public class ItalicButton {
    private TextEdittor edittor;

    public ItalicButton(TextEdittor edittor){
        this.edittor=edittor;
    }

    public void click(){
        edittor.italicizeText();
    }
}
