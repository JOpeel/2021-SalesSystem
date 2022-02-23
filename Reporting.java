import java.util.ArrayList;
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
