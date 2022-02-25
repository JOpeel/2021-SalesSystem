import java.util.ArrayList;
import java.util.Objects;

/**
* This is the Branch class which primarily stores an ArrayList of Sales. This is so every Branch object can have multiple Sale objects associated with it.
 * <br>
 * Furthermore, this class has methods to get sales with a greater value than input, get the average sale value for a given year, and return the largest sale for the branch.
 */
public class Branch {
    private String name;
    private ArrayList<Sale> sales;
    private String branchSalesData;

    /**
     * This is the constructor for the branch class, creates list of sales and gives branch a name.
     * @param name the name of the branch
     */
    public Branch(String name) {
        this.name = name;
        sales = new ArrayList<Sale>();
    }

    public void addSale(Sale newSale){
        sales.add(newSale);
    }

    public String getName(){
        return name;
    }

    public ArrayList<Sale> getSales(){
        return this.sales;
    }

    /**
     * @Return This returns all attributes of all sales for a given branch as a string
     */

    public String getSalesData(){
        branchSalesData = "";
        for (int i=0;i<=sales.size() - 1; i++){
            branchSalesData += sales.get(i).getString();
        }
        return branchSalesData;
    }

    /**
     *
     * @param inputValue the value that Sales should be greater than
     * @return The list of sales which meet this input value requirement.
     */
    public ArrayList<Sale> getSalesWhereValueGreaterThan(Float inputValue){
        ArrayList<Sale> largeSales = new ArrayList<Sale>();

        for(Sale s: sales){
            if(s.getValue() > inputValue){
                largeSales.add(s);
            }
        }

        return largeSales;
    }

    /**
     *
     * @param year takes in the year that the sales were made
     * @return returns the average values of sales in this year
     */
    public Float getAverageSaleValueForYear(Integer year){
        float saleValueAvg = 0;
        float saleValueTotal = 0;
        Integer x = 0;

        for (int i=0;i<=sales.size() - 1; i++) {
            if(Objects.equals(sales.get(i).getYearSold(), year)){
                saleValueTotal += sales.get(i).getValue();
                x += 1;
            }
        }

        saleValueAvg = saleValueTotal/x;
        return saleValueAvg;
    }

    /**
     *
     * @return returns largest sale that a branch has made
     */
    public Sale getLargestSale(){
        Float largestSaleValue = 0F;
        Sale largestSale = null;

        for(Sale s: sales){
            if(s.getValue() > largestSaleValue){
                largestSaleValue = s.getValue();
                largestSale = s;
            }

        }

        return largestSale;
    }
}
