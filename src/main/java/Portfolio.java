import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;


public class Portfolio {
    private BigDecimal cash = new BigDecimal("10000");
    private Map<String, Integer> owned = new HashMap<>();

    public void buy(String symbol, Integer qty, BigDecimal price ) {
        if(qty <= 0 || price.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("no qty or price less than 1");
        }
        BigDecimal bought = price.multiply(BigDecimal.valueOf(qty));
        BigDecimal left = cash.subtract(bought);
        if (left.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("not enough cash");
        } else {
            cash = left;
            owned.merge(symbol, qty, Integer::sum);
        }
    }

    public void sell(String symbol, Integer qty, BigDecimal price ) {

        if( qty <= 0 || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("no qty or price less than 1");
        }
        if(owned.get(symbol) == null || owned.get(symbol) < qty ){
            throw new IllegalArgumentException("not enough owned to sell");
        }
        BigDecimal sold = price.multiply(BigDecimal.valueOf(qty));
        cash = cash.add(sold);
        owned.put(symbol, owned.get(symbol) - qty);
        }


    @Override
    public String toString() {
        return "Portfolio{" +
                "cash=" + cash +
                ", owned=" + owned +
                '}';
    }
}



