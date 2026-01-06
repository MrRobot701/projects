package taskFive;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class BookHappiness {

    private final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) {
        BookHappiness bookHappiness = new BookHappiness();
        int[] params = bookHappiness.getParameters();
        int happinessDuration = bookHappiness.countDaysOfHappiness(params);
        System.out.println(happinessDuration);
        System.out.println(bookHappiness.dummyCount(params));
    }

    public int dummyCount(int[] params) {
        int k = params[0];
        int m = params[1];
        int d = params[2] - 2;
        double b = 1 - 10*k/7.0;
        int n = (int)(-b + Math.sqrt(b*b + 8*m))/2;
        return n;
    }

    private int N(int n, int d) {
        if (d < 7 - n%7) {
            return n/7;
        } else {
            return n/7 + 1;
        }
    }

    public int countDaysOfHappiness(int[] params) {
        int k = params[0];
        int m = params[1];
        int d = params[2] - 2;
        int dayNumber = 0;
        int booksToRead;
        int newBooks = m;
        while (newBooks >= 0){
            d = (d + 1)%7;
            dayNumber++;
            booksToRead = dayNumber;
            newBooks = newBooks + k*dayContribution(d) - booksToRead;
        }
        return --dayNumber;
    }

    private int dayContribution(int n) {
        return n == 6 || n == 5 ? 0 : 1;
    }

    public int[] getParameters() {
        return Arrays.stream(getUserInputLine().split("\s"))
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    public String getUserInputLine() {
        String input = null;
        try {
            input = reader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return input;
    }
}
