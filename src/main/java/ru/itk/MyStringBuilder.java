package ru.itk;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class MyStringBuilder {

    private final static int CAPACITY = 16;
    private char[] chars;
    private int count;
    private final Deque<Snapshot> savedHistory = new ArrayDeque<>();

    private class Snapshot {

        private final char[] savedChar;
        private final int savedCount;

        public Snapshot() {

            this.savedChar = Arrays.copyOf(chars, count);
            this.savedCount = count;

        }

    }

    public MyStringBuilder() {
        this.chars = new char[CAPACITY];
    }

    public MyStringBuilder(String str) {

        this.chars = new char[str.length() + CAPACITY];
        count = str.length();
        str.getChars(0, count, chars, 0);

    }


    public MyStringBuilder append(String str) {

        savedHistory.push(new Snapshot());

        if (str == null) {
            str = "null";
        }

        int length = str.length();
        ensureCapacity(count + length);
        str.getChars(0, length, chars, count);
        count += length;


        return this;

    }

    public MyStringBuilder delete(int start, int end) {

        int count = this.count;

        if (end > count) {
            end = count;
        }

        checkRange(start, end, count);

        savedHistory.push(new Snapshot());

        System.arraycopy(chars, end, chars, start, count - end);
        this.count -= (end - start);


        return this;

    }

    public void undo() {

        if (savedHistory.isEmpty()) {
            System.out.println("Отменять нечего");
            return;
        }

        Snapshot snapshot = savedHistory.pop();
        this.count = snapshot.savedCount;
        this.chars = Arrays.copyOf(snapshot.savedChar, snapshot.savedCount);

    }

    @Override
    public String toString() {
        char[] copy = new char[count];

        System.arraycopy(chars, 0, copy, 0, count);

        return "MyStringBuilder{" +
                "chars=" + Arrays.toString(copy) +
                '}';
    }

    private void ensureCapacity(int neededCapacity) {

        if (neededCapacity > chars.length) {

            int newCapacity = chars.length * 2 + 2;

            if (newCapacity < neededCapacity) {
                newCapacity = neededCapacity;
            }

            chars = Arrays.copyOf(chars, newCapacity);

        }

    }

    private void checkRange(int start, int end, int count) {
        if (start < 0 || start > count || start > end) {
            throw new StringIndexOutOfBoundsException(start);
        }
    }

}
