package ru.netology.stats;

public class StatsService {
    public long minSales(long[] sales) {
        int minMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) { // значит, в рассматриваемом i-м месяце продаж меньше
                minMonth = i; // запомним его как минимальный
            }
        }
        return minMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public long maxSales(long[] sales) {
        int maxMonth = 0;
        for (int i = 1; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) {
                maxMonth = i;
            }
        }
        return maxMonth + 1;
    }

    public long allSales(long[] sales) {
        long amount = 0;
        for (long i : sales) {
            amount += i;
        }
        return amount;
    }

    public long averageSales(long[] sales) {
        long amount = 0;
        for (long i : sales) {
            amount += i;
        }
        return amount / 12;
    }

    public int belowAverage(long[] sales) {
        if (sales.length == 0) {
            throw new IllegalArgumentException();
        }
        double average = countMonthsBelowAverage(sales);
        int count = 0;
        for (long sale : sales) {
            if (sale < average) { // проверяем на меньше среднего
                count++;
            }
        }
        return count;
    }

    private double countMonthsBelowAverage(long[] sales) {
        return (double) salesAboveAverage(sales) / sales.length;
    }

    private long salesAboveAverage(long[] sales) {
        long sum = 0;
        for (long sale : sales) {
            sum += sale;
        }
        return sum;
    }

    public int aboveAverage(long[] sales) {
        if (sales.length == 0) {
            throw new IllegalArgumentException();
        }
        double average = calculateAverage(sales);
        int count = 0;
        for (long sale : sales) {
            if (sale > average) { // проверяем на ,больше среднего
                count++;
            }
        }
        return count;
    }

    private double calculateAverage(long[] sales) {
        return (double) salesBelowAverage(sales) / sales.length;
    }

    private long salesBelowAverage(long[] sales) {
        long sum = 0;
        for (long sale : sales) {
            sum += sale;
        }
        return sum;
    }


}



