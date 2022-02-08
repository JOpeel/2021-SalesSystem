public class Sale {
    String houseNo;
    String postcode;
    Float value;
    String monthSold;
    Integer yearSold;
    String saleData;

    public Sale(String houseNo, String postcode, Float value, String monthSold, Integer yearSold) {
        this.houseNo = houseNo;
        this.postcode = postcode;
        this.value = value;
        this.monthSold = monthSold;
        this.yearSold = yearSold;

    }

    public String getHouseNo(){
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

    public String getString() {
        saleData = "";
        saleData += this.houseNo;
        saleData += this.postcode;
        saleData += String.valueOf(this.value);
        saleData += this.monthSold;
        saleData += String.valueOf(this.yearSold);
        return saleData;
    }
}
