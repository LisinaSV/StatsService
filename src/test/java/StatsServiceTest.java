import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.netology.stats.StatsService;

public class StatsServiceTest {
    @Test
    public void minSales() {
        StatsService service = new StatsService();
        long[] minSales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expectedSale = 9;
        long minMonth = service.minSales(minSales);
        Assertions.assertEquals(expectedSale, minMonth);
    }

    @Test
    public void maxSales() {
        StatsService service = new StatsService();
        long[] maxSales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expectedSale = 8;
        long maxMonth = service.maxSales(maxSales);
        Assertions.assertEquals(expectedSale, maxMonth);
    }

    @Test
    public void allSales() {
        StatsService service = new StatsService();
        long[] amount = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expectedSale = 8 + 15 + 13 + 15 + 17 + 20 + 19 + 20 + 7 + 14 + 14 + 18;
        ;
        long month = service.allSales(amount);
        Assertions.assertEquals(expectedSale, month);
    }

    @Test
    public void averageSales() {
        StatsService service = new StatsService();
        long[] amount = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expectedSale = (8 + 15 + 13 + 15 + 17 + 20 + 19 + 20 + 7 + 14 + 14 + 18) / 12;
        ;
        long month = service.averageSales(amount);
        Assertions.assertEquals(expectedSale, month);
    }

    @Test
    public void belowAverage() {
        StatsService service = new StatsService();
        long[] minAmount = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int expectedCount = 5;
        long month = service.belowAverage(minAmount);
        Assertions.assertEquals(expectedCount, month);
    }

    @Test
    public void aboveAverage() {
        StatsService service = new StatsService();
        long[] minAmount = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int expectedCount = 5;
        long month = service.belowAverage(minAmount);
        Assertions.assertEquals(expectedCount, month);
    }
}

