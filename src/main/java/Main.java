import java.math.BigDecimal;

public class Main  {
    public static void main(String[] args){
       Portfolio myPortfolio = new Portfolio();
       myPortfolio.buy("AAPL", 20, new BigDecimal("300"));
       System.out.println(myPortfolio);
       myPortfolio.sell("AAPL", 10, new BigDecimal("500"));
       System.out.println(myPortfolio);
       try {
           myPortfolio.buy("AAPL", 100000000, new BigDecimal("300"));
       } catch (Exception e) {
           System.out.println(e.getMessage());
       }
       }



}
