package org.example.BehaviouralPattern.CommandPattern;

public class WithoutCommandPattern {
    public static void main(String[] args) {
        TextEdittor edittor = new TextEdittor();

        BoldButton boldButton = new BoldButton(edittor);
        boldButton.click();

        ItalicButton italicButton = new ItalicButton(edittor);
        italicButton.click();


    }
}
