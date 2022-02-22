public class Sale {
    private Integer houseNo;
    private String postcode;
    private Float value;
    private String monthSold;
    private Integer yearSold;
    private String saleData;
    private String saleBranch;

    public Sale(Integer houseNo, String postcode, Float value, String monthSold, Integer yearSold, String saleBranch) {
        this.houseNo = houseNo;
        this.postcode = postcode;
        this.value = value;
        this.monthSold = monthSold;
        this.yearSold = yearSold;
        this.saleBranch = saleBranch;
    }

    public Integer getHouseNo(){
        return this.houseNo;
    }

    public String getPostcode(){
        return this.postcode;
    }

    public Float getValue(){
        return this.value;
    }

    public String getMonthSold(){
        return this.monthSold;
    }

    public Integer getYearSold(){
        return this.yearSold;
    }

    public String getSaleBranch(){
        return this.saleBranch;
    }

    public String getString() {
        saleData = "";
        saleData += "House Number: ";
        saleData += this.houseNo;
        saleData += "\n";
        saleData += "Postcode: ";
        saleData += this.postcode;
        saleData += "\n";
        saleData += "Value: ";
        saleData += String.valueOf(this.value);
        saleData += "\n";
        saleData += "Month Sold: ";
        saleData += this.monthSold;
        saleData += "\n";
        saleData += "Year Sold: ";
        saleData += String.valueOf(this.yearSold);
        saleData += "\n";
        saleData += "Branch: ";
        saleData += this.saleBranch;
        return saleData;
    }
}
