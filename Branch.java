import java.util.ArrayList;
public class Branch {
    String name;
    ArrayList<Sale> sale;
    String saleData;
    Integer year;


    public Branch(String name, ArrayList<Sale> sale) {
        this.name = name;
        this.sale = sale;
    }

    public String getName(){
        return name;
    }

    public ArrayList<Sale> getSale(){
        return this.sale;
    }

    public String getSalesData(){
        saleData = "";
        for (int i=0;i<=sale.size(); i++){
            saleData += sale.get(i).getHouseNo();
            saleData += sale.get(i).getPostcode();
            saleData += String.valueOf(sale.get(i).getValue());
            saleData += sale.get(i).getMonthSold();
            saleData += String.valueOf(sale.get(i).getYearSold());
        }
        return saleData;
    }

    public String getSalesWhereValueGreaterThan(String inputValue){

        saleData = "";
        Sale[] saleSelected = new Sale[sale.size()];
        Integer x = 0;
        for (int i=0;i<=sale.size(); i++) {
            if(sale.get(i).getValue() > Integer.valueOf(inputValue)) {
                saleSelected[x] = sale.get(i);
                x += 1;
            }
        }
        for (int i=0;i<=saleSelected.length; i++){
            saleData += saleSelected[i].getHouseNo();
            saleData += saleSelected[i].getPostcode();
            saleData += String.valueOf(saleSelected[i].getValue());
            saleData += saleSelected[i].getMonthSold();
            saleData += String.valueOf(saleSelected[i].getYearSold());
        }
        return saleData;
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