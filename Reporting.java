import java.util.ArrayList;
public class Reporting {
    ArrayList<Branch> branches;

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
                branchName = branches.get(i).getName();
            }
        }

        return branchName;
    }

    public String getLargestSale(){
        String largestSaleValue = "";
        float largestSale = 0;

        ArrayList<Sale> allSaleList = new ArrayList<Sale>();

        for(Integer i = 0; i <= branches.size() - 1; i++){
            allSaleList.addAll(branches.get(i).getSales());
        }
        System.out.println(allSaleList);

        for(Integer i = 0; i <= allSaleList.size() - 1; i++){
            if(allSaleList.get(i).getValue() > largestSale){
                largestSale = allSaleList.get(i).getValue();
                largestSaleValue = allSaleList.get(i).getString();
            }
        }
        System.out.println(largestSaleValue);
        return largestSaleValue;
    }

    public String getSalesWithGreaterValueThan(float value){
        String saleList = "";

        ArrayList<Sale> allSaleList = branches.get(0).getSales();

        for(Integer i = 1; i <= branches.size() - 1; i++){
            allSaleList.addAll(branches.get(i).getSales());
        }
        for(Integer i = 0; i <= allSaleList.size() - 1; i++){
            if(allSaleList.get(i).getValue() > value) {
                saleList += "/n";
                saleList += (allSaleList.get(i).getString());
            }
        }

        return saleList;
    }
}
