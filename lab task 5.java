import java.util.Scanner;

class Date {
    private int month, day, year;

    Date(int month, int day, int year) {
        this.month = month;
        this.day = day;
        this.year = year;
    }

    // Getters
    int getMonth() {
        return this.month;
    }

    int getDay() {
        return this.day;
    }

    int getYear() {
        return this.year;
    }

    // Setters
    void setMonth(int month) {
        this.month = month;
    }

    void setDay(int day) {
        this.day = day;
    }

    void setYear(int year) {
        this.year = year;
    }

    void displayDate() {
        System.out.println(month + "/" + day + "/" + year);
    }
}

public class Main {
    public static void main(String[] args) {
        Date date = new Date(2, 4, 2005);

        date.setDay(18);
        date.setYear(2006);
        date.setMonth(11);

        date.displayDate();
    }
}