package com.example.stringbuilder;

public class Main {
    public static void main(String[] args) {

        MyStringBuilder sb = new MyStringBuilder();

        sb.append("Hello");
        sb.append(" World");
        System.out.println("After append: " + sb);

        sb.undo();
        System.out.println("After undo: " + sb);

        sb.insert(5, " Java");
        System.out.println("After insert: " + sb);

        sb.delete(5, 10);
        System.out.println("After delete: " + sb);

        sb.undo();
        System.out.println("After undo: " + sb);
    }
}
