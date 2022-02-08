import java.util.ArrayList;
public class Branch {
    String name;
    ArrayList<Sale> sale;
    String branchSalesData;


    public Branch(String name) {
        this.name = name;
        sale = new ArrayList<Sale>();
    }

    public void addSale(Sale newSale){
        sale.add(newSale);
    }

    public String getName(){
        return name;
    }

    public ArrayList<Sale> getSale(){
        return this.sale;
    }

    public String getSalesData(){
        branchSalesData = "";
        for (int i=0;i<=sale.size(); i++){
            branchSalesData += sale.get(i).getString();
        }
        return branchSalesData;
    }

    public String getSalesWhereValueGreaterThan(String inputValue){

        branchSalesData = "";
        ArrayList<Sale> saleSelected = new ArrayList<Sale>();

        for (int i=0;i<=sale.size(); i++) {
            if(sale.get(i).getValue() > Integer.valueOf(inputValue)) {
                saleSelected.add(sale.get(i));
            }
        }
        for (int i=0;i<=saleSelected.size(); i++){
            branchSalesData+= saleSelected.get(i).getString();
        }
        return branchSalesData;
    }
    public Float getAverageSaleValueForYear(Integer year){
        float saleValueAvg;
        float saleValueTotal = 0;
        Integer x = 0;

        for (int i=0;i<=sale.size(); i++) {
            if(sale.get(i).getYearSold() == year){
                saleValueTotal += sale.get(i).getValue();
                x += 1;
            }
        }

        saleValueAvg = saleValueTotal/x;

        return saleValueAvg;
    }
}

//string.valueof()