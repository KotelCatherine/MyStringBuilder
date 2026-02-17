package ru.itk;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        MyStringBuilder strBuilder = new MyStringBuilder("Bandl!");

        System.out.println("chars " + strBuilder);

        strBuilder.append("Hello ");
        System.out.println("append Hello " + strBuilder);

        strBuilder.append("world ");
        System.out.println("append world " + strBuilder);

        strBuilder.delete(6,11);
        System.out.println("delete world " + strBuilder);

        strBuilder.undo();
        System.out.println("undo " + strBuilder);

    }
}