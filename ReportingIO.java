import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.ArrayList;
public class ReportingIO {
    String branchName;
    static Reporting ReportingObj = new Reporting();
    public static void main(String[] args) {

        Scanner newScanner = new Scanner(System.in);

        System.out.println("Menu:");
        System.out.println("1) enter Branch data");
        System.out.println("2) enter Sale data:");
        System.out.println("3) Reporting options");



        if(newScanner.nextLine().equals("1")){
            System.out.println("enter name of branch:");
            String branchName = newScanner.nextLine();
            createBranch(branchName, ReportingObj);
            main(null);
        } else if(newScanner.nextLine().equals("2")) {
            //enter sale data
            System.out.println("enter sale data:");
            System.out.println("House Number:");
            Integer houseNo = Integer.parseInt(newScanner.nextLine());
            System.out.println("Postcode:");
            String postcode = newScanner.nextLine();
            System.out.println("Value of sale:");
            Float value = Float.parseFloat(newScanner.nextLine());
            System.out.println("Month of sale:");
            String monthSold  = newScanner.nextLine();
            System.out.println("Year of sale:");
            Integer yearSold = Integer.parseInt(newScanner.nextLine());
            System.out.println("Which branch made the sale:");
            String saleBranch = newScanner.nextLine();

            createSale(houseNo, postcode, value, monthSold, yearSold, saleBranch);

            main(null);
        } else if(newScanner.nextLine().equals("3")) {
            //view reporting options
            System.out.println("reporting options:");
            System.out.println("1) Return branch with highest average sale in given year:");
            System.out.println("2) Get largest sale of given branch:");
            System.out.println("3) Get a list of sales with a greater value than input:");

            if(newScanner.nextLine().equals("1")){

            }

        } else {
            System.out.println("input not valid");
            main(null);
        }

    }

    public static void createBranch(String newBranchName, Reporting ReportingObj){
        //create branch
        System.out.println("creating branch");
        Branch newBranch = new Branch(newBranchName);
        ReportingObj.addBranch(newBranch);
    }

    public static void createSale(Integer houseNo, String postcode, Float value, String monthSold, Integer yearSold, String saleBranch){
        Integer x = 0;
        ArrayList<Branch> allBranches = ReportingObj.getBranches();
        for(Branch b : allBranches){
            if(b.getName() == saleBranch){
                Sale newSale = new Sale(houseNo, postcode, value, monthSold, yearSold, saleBranch);
                b.addSale(newSale);
                x = 1;
            }

        }
        if(x==0){
            System.out.println("Please enter details for branch first before adding a sale for that branch.");
        }
    }
}
