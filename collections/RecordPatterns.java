import static java.lang.IO.println;

record Cell(int r, int c) {
}

void main() {
    recordPatternDemo();
}

void recordPatternDemo() {
    Object obj = new Cell(2, 3);
    if (obj instanceof Cell(int r, int c)) {
        println("record=" + (r + c));
    }
}
