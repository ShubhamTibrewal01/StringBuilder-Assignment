package com.example.stringbuilder;

import java.util.Stack;

public class MyStringBuilder {

    private char[] value;
    private int count;
    private Stack<String> history;

    public MyStringBuilder() {
        value = new char[16];
        count = 0;
        history = new Stack<>();
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity > value.length) {
            int newCapacity = value.length * 2;
            char[] newArray = new char[newCapacity];
            System.arraycopy(value, 0, newArray, 0, count);
            value = newArray;
        }
    }

    private void saveState() {
        history.push(this.toString());
    }

    public MyStringBuilder append(String str) {
        if (str == null) return this;
        saveState();
        int len = str.length();
        ensureCapacity(count + len);
        for (int i = 0; i < len; i++) {
            value[count++] = str.charAt(i);
        }
        return this;
    }

    public MyStringBuilder delete(int start, int end) {
        if (start < 0 || end > count || start > end) return this;
        saveState();
        int len = end - start;
        for (int i = start; i < count - len; i++) {
            value[i] = value[i + len];
        }
        count -= len;
        return this;
    }

    public MyStringBuilder insert(int offset, String str) {
        if (offset < 0 || offset > count || str == null) return this;
        saveState();
        int len = str.length();
        ensureCapacity(count + len);
        for (int i = count - 1; i >= offset; i--) {
            value[i + len] = value[i];
        }
        for (int i = 0; i < len; i++) {
            value[offset + i] = str.charAt(i);
        }
        count += len;
        return this;
    }

    public MyStringBuilder undo() {
        if (!history.isEmpty()) {
            String prev = history.pop();
            value = prev.toCharArray();
            count = value.length;
        }
        return this;
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }
}
