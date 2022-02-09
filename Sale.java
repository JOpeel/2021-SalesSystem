public class Sale {
    Integer houseNo;
    String postcode;
    Float value;
    String monthSold;
    Integer yearSold;
    String saleData;
    String saleBranch;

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
        saleData += this.houseNo;
        saleData += this.postcode;
        saleData += String.valueOf(this.value);
        saleData += this.monthSold;
        saleData += String.valueOf(this.yearSold);
        saleData += this.saleBranch;
        return saleData;
    }
}
