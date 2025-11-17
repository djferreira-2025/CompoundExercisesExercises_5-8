
void main() {
    Interval in = new Interval(3.3, 8.1);
    IO.println(in.isEmpty());
    IO.println(in.contains(3.2));
    double[] array = new double[] {1.1,2.2,1.5};
    Interval test = DoubleStats.valueRange(array);
    IO.println("min:" + test.min() + "max:" + test.max());
    IO.println(DoubleStats.count(array,new Interval(1.2,1.3)));
    IO.println(Arrays.toString(DoubleStats.filter(array, new Interval(1.0, 2.3))));
}
