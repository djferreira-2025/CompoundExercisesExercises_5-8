public record Interval(double min, double max) {

    boolean isEmpty() {
        return min > max;
    }

    boolean contains(double value) {
        return value >= min && value <= max;
    }

}

