package org.example.BehaviouralPattern.CommandPattern;

public class BoldButton {

    private TextEdittor edittor;
    public BoldButton(TextEdittor edittor){
        this.edittor=edittor;
    }

    public void click(){
        edittor.boldText();
    }
}
