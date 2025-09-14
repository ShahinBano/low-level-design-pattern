package org.example.BehaviouralPattern.CommandPattern;

public class BoldCommand implements Command {

    private TextEdittor edittor;

    public BoldCommand(TextEdittor edittor) {
        this.edittor = edittor;
    }

    @Override
    public void execute() {
        edittor.boldText();
    }
}