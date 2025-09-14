package org.example.BehaviouralPattern.CommandPattern;

public class ChangeColor implements Command{

    private TextEdittor edittor;

    public ChangeColor(TextEdittor edittor){
        this.edittor=edittor;
    }

    @Override
    public void execute() {
        edittor.changeColor();
    }
}
