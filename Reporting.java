import java.util.ArrayList;

/**
 * This is the Reporting class which contains a list of all branches, and methods to report on data about branches.
 * <br>
 * This includes methods to return sales with a greater value than input, largest sale overall, and branch with highest average sale for year.
 */
public class Reporting {

    private ArrayList<Branch> branches;

    public Reporting(){
        branches = new ArrayList<Branch>();
    }

    public void addBranch(Branch newBranch){
        branches.add(newBranch);
    }

    public ArrayList<Branch> getBranches(){
        return this.branches;
    }

    /**
     *
     * @param year the year in which to compare sales branches made
     * @return returns name of Branch with largest avg sale value
     * This uses the avg sale value method of branch.java to compare averages
     */

    public String getBranchWithLargestAvgSaleValueForYear(Integer year){
        String branchName = "";
        float currentValue = 0;

        for(Integer i = 0; i<= branches.size() - 1; i++){
            if(branches.get(i).getAverageSaleValueForYear(year) >= currentValue){
                currentValue = branches.get(i).getAverageSaleValueForYear(year);
                branchName = branches.get(i).getName() + "\n" + String.valueOf(currentValue);
            }
        }

        return branchName;
    }

    /**
     * uses "largest sale" method of Branch to compare largest sale from each branch to get largest sale overall
     * @return Attributes of largest Sale as string.
     */
    public String getLargestSale(){

        String largestSaleData = "";
        float largestSaleValue = 0;

        for(Branch b: branches){
            if(b.getLargestSale().getValue() > largestSaleValue){
                largestSaleValue = b.getLargestSale().getValue();
                largestSaleData = b.getLargestSale().getString();
            }
        }

        return largestSaleData;
    }


    /**
     *
     * @param value value which sales returned must be greater than
     * @return returns attributes of these selected sales as a string
     */
    public String getSalesWithGreaterValueThan(float value){

        String saleListData = "";
        ArrayList<Sale> largeSalesList = new ArrayList<Sale>();

        for(Branch b: branches){
            largeSalesList.addAll(b.getSalesWhereValueGreaterThan(value));
        }

        for (Sale s: largeSalesList){
            saleListData += s.getString();
            saleListData += "\n";

        }
        return saleListData;
    }
}
