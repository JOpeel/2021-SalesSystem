import java.util.ArrayList;
public class Branch {
    private String name;
    private ArrayList<Sale> sales;
    private String branchSalesData;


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

    public String getSalesData(){
        branchSalesData = "";
        for (int i=0;i<=sales.size() - 1; i++){
            branchSalesData += sales.get(i).getString();
        }
        return branchSalesData;
    }

    public String getSalesWhereValueGreaterThan(String inputValue){

        branchSalesData = "";
        ArrayList<Sale> saleSelected = new ArrayList<Sale>();

        for (int i=0;i<=sales.size() - 1; i++) {
            if(sales.get(i).getValue() > Integer.valueOf(inputValue)) {
                saleSelected.add(sales.get(i));
            }
        }
        for (int i=0;i<=saleSelected.size() - 1; i++){
            branchSalesData+= saleSelected.get(i).getString();
        }
        return branchSalesData;
    }
    public Float getAverageSaleValueForYear(Integer year){
        System.out.println(this.getSales());
        float saleValueAvg;
        float saleValueTotal = 0;
        Integer x = 0;

        for (int i=0;i<=sales.size() - 1; i++) {
            if(sales.get(i).getYearSold() == year){
                saleValueTotal += sales.get(i).getValue();
                x += 1;
            }
        }

        saleValueAvg = saleValueTotal/x;
        System.out.println(saleValueAvg);
        return saleValueAvg;
    }
}

//string.valueof()