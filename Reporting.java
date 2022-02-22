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
        System.out.println(year);
        String branchName = "";
        float currentValue = 0;

        for(Integer i = 0; i<= branches.size() - 1; i++){
            System.out.println(i);
            if(branches.get(i).getAverageSaleValueForYear(year) >= currentValue){
                currentValue = branches.get(i).getAverageSaleValueForYear(year);
                System.out.println(currentValue);
                branchName = branches.get(i).getName() + "\n" + String.valueOf(currentValue);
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

        for(Integer i = 0; i <= allSaleList.size() - 1; i++){
            if(allSaleList.get(i).getValue() > largestSale){
                largestSale = allSaleList.get(i).getValue();
                largestSaleValue = allSaleList.get(i).getString();
            }
        }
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
                saleList += "\n";
                saleList += (allSaleList.get(i).getString());
                saleList += "\n";
            }
        }

        return saleList;
    }
}
