public class Sale {
    String houseNo;
    String postCode;
    Float value;
    String monthSold;
    Integer yearSold;

    public Sale(String houseNo, String postCode, Float value, String monthSold, Integer yearSold) {
        this.houseNo = houseNo;
        this.postCode = postCode;
        this.value = value;
        this.monthSold = monthSold;
        this.yearSold = yearSold;

    }

    public String getHouseNo(){
        return this.houseNo;
    }
}
