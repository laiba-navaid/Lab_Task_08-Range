// Range.java
public class Range {
    private int start; // which stair you start on
    private int stop; // he last stair you can reach (but not step over)
    private int step; // how big your jumps are

    // Constructor 1: only stop
    public Range(int stop) {
        this.start = 0; // initializing start value = 0, by default
        this.stop = stop;
        this.step = 1; // initializing step value = 1, by default
    }

    // Constructor 2: start, stop
    public Range(int start, int stop) {
        this.start = start;
        this.stop = stop;
        this.step = 1; // initializing step value = 1, by default (fixed step value)
    }

    // Constructor 3: start, stop, step
    public Range(int start, int stop, int step) {
        this.start = start;
        this.stop = stop;
        this.step = step;
    }

    // Getters

    public int getStart() {
        return start;
    }

    public int getStop() {
        return stop;
    }

    public int getStep() {
        return stop;
    }

    // get i-th element ( element at index i) // i = how many jumps you already made
    public int get(int i) { // passing index value
        if(i < 0 || i >= length()){
            throw new IndexOutOfBoundsException("Index " + i + " out of range.");
        }
        return start + (i * step); // Start stair + jumps × step size = which stair you’re on now.
    }

    // Length of Range ==> How many jumps can I make from "start" before I reach (but not pass) "stop".

    // (stop - start) This tells us the total distance to cover btw start and stop. (this doesn't include starting and ending point)
    // ** Remember: ** we also count the starting position. Finally, add your starting stair into the count.
    // (+ step - 1) It’s like rounding up to make sure we include the last valid number.
    // (Divide by step) Now we check how many jumps of "step" size fit inside.

    public int length() {
        return Math.max(0, (stop - start + step - 1) / step);
        // It simply returns the bigger of the two numbers. Math.max(0, x) → if x is negative, it returns 0. If x is positive, it returns x.
        // Math.max(0, …) is just a safety guard to make sure length is never negative. even when the range is empty or invalid.
        // e.g., Range r = new Range(10, 5); start=10, stop=5, step=1 ==> 5 - 10 = -5
    }

    // to String
    @Override
    public String toString() {
        // StringBuilder is like a box where we build a string piece by piece.
        // We start with "[" because we want the output to look like a list: [ ... ].
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < length(); i++) {
            sb.append(get(i)); // get(i) => gives us the i-th "number" of the Range. sb.append(get(i)) => adds that number into the string.
            if (i < length() - 1) sb.append(", "); // If it’s not the last number, add a comma + space. If it is the last number, don’t add a comma (so we don’t end with [1, 3, 5, ]).
        }
        sb.append("]"); // append => adds "]". Now we finish the string with ].

        return sb.toString(); // toString() ==> converts the StringBuilder Object "sb" into a normal String we can print.
    }




}
