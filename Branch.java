public class Branch {
    String name;
    Sale[] sale;
    String saleData;

    public Branch(String name, Sale[] sale) {
        this.name = name;
        this.sale = sale;
    }

    public String getName(){
        return name;
    }

    public String getSales(){
        saleData = "";
        for (int i=0;i<=sale.length; i++){
            saleData += sale[i].getHouseNo();
            saleData += sale[i].getPostcode();
            saleData += String.valueOf(sale[i].getValue());
            saleData += sale[i].getMonthSold();
            saleData += String.valueOf(sale[i].getYearSold());
        }
        return saleData;
    }

    public String getSaleWhereValue(String inputValue){

        saleData = "";
        Sale[] saleSelected = new Sale[sale.length];
        Integer x = 0;
        for (int i=0;i<=sale.length; i++) {
            if(sale[i].getValue() > Integer.valueOf(inputValue)) {
                saleSelected[x] = sale[i];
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
}

//string.valueof()