import java.util.Arrays;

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

    /**
     *
     * @param array
     * @return Returns a new Interval with the min and max of the array
     */
    public static Interval valueRange(double[] array) {
        return new Interval(min(array), max(array));
    }

    /**
     *
     * @param array
     * @param interval
     * @return Returns the number of occurrences of a value in the closed interval
     */
    public static int count(double[] array, Interval interval) {
        int count = 0;
        for (Double value : array) {
            if (interval.contains(value)){
                count ++;
            }
        }
        return count;
    }

    public static double[] filter(double[] array, Interval interval) {
        double[] newArray = new double[count(array, interval)];
        int newIndex = 0;

        for (int i = 0; i < newArray.length; i++) {
            if (interval.contains(array[i])){
                newArray[newIndex] = array[i];
                newIndex ++;
            }
        }

        return newArray;
    }

}
