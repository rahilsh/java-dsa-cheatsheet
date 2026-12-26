import static java.lang.IO.println;

/* Record holding a cell's row and column coordinates. */
record Cell(int r, int c) {
}

void main() {
    recordPatternDemo();
}

/* Destructures a Cell with an instanceof record pattern and prints the sum of its coordinates. */
void recordPatternDemo() {
    Object obj = new Cell(2, 3);
    if (obj instanceof Cell(int r, int c)) {
        println("record=" + (r + c));
    }
}
