package entities;

import java.util.ArrayList;
import java.util.List;

public class NumberStats {

    // attributes
    private List<Integer> numbers = new ArrayList<>();
    private List<Integer> evens = new ArrayList<>();

    // methods
    public void addNumbers(int num) {
        numbers.add(num);
    }

    public int sum() {
        int sum = 0;
        for (Integer n : numbers) {
            sum += n;
        }

        return sum;
    }

    public double average() {
        return (double) sum() / numbers.size();
    }

    public int maxNum() {
        int maxNum = numbers.getFirst();
        for (Integer n : numbers) {
            if (n > maxNum) {
                maxNum = n;
            }
        }

        return maxNum;
    }

    public int countEven() {
        return getEvens().size();
    }

    public List<Integer> getEvens() {
        List<Integer> evens = new ArrayList<>(); // lista nova a cada chamada
        for (int n : numbers) {
            if (n % 2 == 0) {
                evens.add(n);
            }
        }
        return evens;
    }
}
