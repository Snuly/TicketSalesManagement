import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TicketManager {
    private final List<Double> prices;

    public TicketManager() {
        this.prices = new ArrayList<>();
    }

    // Add a ticket
    public boolean addPrice(double price) {
        if (price < 0) return false;
        prices.add(price);
        return true;
    }

    // Update price
    public boolean updatePrice(int index, double newPrice) {
        if (!isValidIndex(index) || newPrice < 0) return false;
        prices.set(index, newPrice);
        return true;
    }

    // Delete price
    public boolean deletePrice(int index) {
        if (!isValidIndex(index)) return false;
        prices.remove(index);
        return true;
    }

    // Return a copy of prices
    public List<Double> listPrices() {
        return new ArrayList<>(prices);
    }

    // Calculate total
    public double totalSales() {
        double total = 0.0;
        for (Double p : prices) total += p;
        return total;
    }

    // Calculate average
    public double averagePrice() {
        if (prices.isEmpty()) return Double.NaN;
        return totalSales() / prices.size();
    }

    // Find max price
    public double maxPrice() {
        if (prices.isEmpty()) return Double.NaN;
        return Collections.max(prices);
    }

    // Find min price
    public double minPrice() {
        if (prices.isEmpty()) return Double.NaN;
        return Collections.min(prices);
    }

    // Count (list size)
    public int count() {
        return prices.size();
    }

    // Index check helper
    public boolean isValidIndex(int index) {
        return index >= 0 && index < prices.size();
    }
}
