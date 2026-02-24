import java.time.Instant;

public class StockByPeriod {
    private int IngredientId;
    private Instant period;
    private Double quantity;

    public StockByPeriod() {
    }

    public int getIngredientId() {
        return IngredientId;
    }

    public Instant getPeriod() {
        return period;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setIngredientId(int ingredientId) {
        IngredientId = ingredientId;
    }

    public void setPeriod(Instant period) {
        this.period = period;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "StockByPeriod{" +
                "IngredientId=" + IngredientId +
                ", period=" + period +
                ", quantity=" + quantity +
                '}';
    }
}
