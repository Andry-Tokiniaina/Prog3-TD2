import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

import static java.time.Instant.now;

public class Main {
    public static void main(String[] args) {
        DataRetriever dataRetriever = new DataRetriever();

        Ingredient i1 = dataRetriever.findIngredientById(1);
        Ingredient i2 = dataRetriever.findIngredientById(2);
        Dish d1 = dataRetriever.findDishById(1);
        System.out.println(d1);
        System.out.println(i1.getStockValueAt(now()));
        System.out.println(dataRetriever.getStockValueAt(Instant.now(), 1));
        System.out.println(i2.getStockValueAt(now()));
        System.out.println(dataRetriever.getStockValueAt(Instant.now(), 2));
        System.out.println(dataRetriever.getDishCost(1));
        System.out.println(d1.getDishCost());
        System.out.println(dataRetriever.getGrossMargin(1));
        System.out.println(d1.getGrossMargin());
        System.out.println(dataRetriever.getStockByPeriod(Periodicity.DAY,
                Instant.parse("2023-01-01T00:00:00Z"),Instant.parse("2024-12-31T00:00:00Z")));
    }
}
