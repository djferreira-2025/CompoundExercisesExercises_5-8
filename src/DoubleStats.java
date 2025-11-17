public class DoubleStats {
    /**
     * Returns the smallest double in the array
     */
    public static double min(double[] array) {
        int i = 1;
        double a = array[0];
        while (i < array.length) {
            if (array[i] < a) {
                a = array[i];
            }
            i++;
        }
        return a;
    }

    /**
     * Returns the largest double in the array
     */
    public static double max(double[] array) {
        int i = 1;
        double a = array[0];
        while (i < array.length) {
            if (array[i] > a) {
                a = array[i];
            }
            i++;
        }
        return a;
    }

    /**
     * Returns the sum of all doubles in the array
     */
    public static double sum(double[] array) {
        int i = 0;
        double a = 0.0;
        while (i < array.length) {
            a += array[i];
            i++;
        }
        return a;
    }

    /**
     * Returns the average of a double array
     */
    public static double average(double[] array) {
        return sum(array) / array.length;
    }

    public static Interval valueRange(double[] array) {
        return new Interval(min(array), max(array));
    }
}
