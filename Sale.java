public class Sale {
    String houseNo;
    String postcode;
    Float value;
    String monthSold;
    Integer yearSold;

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
}
