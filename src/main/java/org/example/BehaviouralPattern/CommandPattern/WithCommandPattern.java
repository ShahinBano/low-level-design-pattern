package org.example.BehaviouralPattern.CommandPattern;

public class WithCommandPattern {

    public static void main(String[] args) {
        TextEdittor edittor = new TextEdittor();

        Button button = new Button();
        button.setCommand(new BoldCommand(edittor));
        button.setCommand(new ChangeColor(edittor));
        button.click();

    }
}
