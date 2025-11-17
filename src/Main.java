
void main() {
    Interval in = new Interval(3.3, 8.1);
    IO.println(in.isEmpty());
    IO.println(in.contains(3.2));
}

record Interval(double min, double max) {

    boolean isEmpty() {
        return min>max;
    }

    boolean contains(double value) {
        return value >= min && value <= max;
    }
}
