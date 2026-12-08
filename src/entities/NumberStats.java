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

    public double avarage() {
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
        for (Integer n : numbers) {
            if (n % 2 == 0) {
                evens.add(n);
            }
        }

        return getEvens().size();
    }

    public List<Integer> getEvens() {
        return List.copyOf(evens);
    }
}
