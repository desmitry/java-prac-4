package prac4;

import java.util.Arrays;
import java.util.Objects;

public class DoubleList {

    private final double[] values;

    public DoubleList(int length) {
        if (length < 0) throw new IllegalArgumentException("Некорректная длина: " + length);
        values = new double[length];
    }

    public void set(int index, double value) {
        Objects.checkIndex(index, values.length);   // IndexOutOfBoundsException при неверном индексе
        values[index] = value;
    }

    public int size() {
        return values.length;
    }

    public double min() {
        checkNotEmpty();
        double min = values[0];
        for (double v : values) if (v < min) min = v;
        return min;
    }

    public double max() {
        checkNotEmpty();
        double max = values[0];
        for (double v : values) if (v > max) max = v;
        return max;
    }

    // считается только по положительным элементам; через логарифмы, чтобы произведение не переполнилось
    public double geometricMean() {
        double logSum = 0;
        int count = 0;
        for (double v : values) {
            if (v > 0) {
                logSum += Math.log(v);
                count++;
            }
        }
        if (count == 0) throw new IllegalStateException("Нет положительных элементов");
        return Math.exp(logSum / count);
    }

    public void print() {
        System.out.println(Arrays.toString(values));
    }

    private void checkNotEmpty() {
        if (values.length == 0) throw new IllegalStateException("Массив пуст");
    }
}
