import java.util.Scanner;
import java.util.ArrayList;
import java.util.Objects;
public class ReportingIO {
    static Reporting ReportingObj = new Reporting();
    private static ArrayList<String> branchNameList = new ArrayList<String>();
    public static void main(String[] args) {
        Scanner newScanner = new Scanner(System.in);
        System.out.println("Menu:");
        System.out.println("1) Create branch");
        System.out.println("2) Create sale");
        System.out.println("3) Reporting options");
        System.out.println("4) End program");
        String nextLine = newScanner.nextLine();

        if(nextLine.equals("1")){
            System.out.println("enter name of branch:");
            String branchName = newScanner.nextLine();
            createBranch(branchName, ReportingObj);
            main(null);
        } else if(nextLine.equals("2")) {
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
        } else if(nextLine.equals("3")) {
            Integer x = 0;
            if(ReportingObj.getBranches().isEmpty()){
                System.out.println("please create a branch first");
                main(null);

            } else{

                for(Branch b:ReportingObj.getBranches()){
                    if (b.getSales().isEmpty() == false){
                        x = 1;
                    }
                }
            }
            if(x == 0){
                System.out.println("at least 1 branch must have a made a sale");
                main(null);
            }
            //view reporting options
            System.out.println("reporting options:");
            System.out.println("1) Return branch with highest average sale in given year:");
            System.out.println("2) Get largest sale for any branch:");
            System.out.println("3) Get a list of sales with a greater value than input:");
            String nextLine2 = newScanner.nextLine();
            if(nextLine2.equals("1")){
                System.out.println("please enter year:");
                String nextLine3 = newScanner.nextLine();
                System.out.println(ReportingObj.getBranchWithLargestAvgSaleValueForYear(Integer.parseInt(nextLine3)));
            } else if (nextLine2.equals("2")) {
                System.out.println(ReportingObj.getLargestSale());
            } else if(nextLine2.equals("3")){
                System.out.println("please enter value:");
                System.out.println(ReportingObj.getSalesWithGreaterValueThan(Integer.parseInt(newScanner.nextLine())));
            }

            main(null);
        }else if (nextLine.equals("4")) {
            System.out.println("ending");
            System.exit(0);
        } else {
            System.out.println("input not valid");
            main(null);
        }

    }

    public static void createBranch(String newBranchName, Reporting ReportingObj){
        //create branch
        if (branchNameList.contains(newBranchName)){
            System.out.println("branch already exists");
            main(null);
        }
        System.out.println("creating branch");
        Branch newBranch = new Branch(newBranchName);
        ReportingObj.addBranch(newBranch);
        branchNameList.add(newBranchName);
    }

    public static void createSale(Integer houseNo, String postcode, Float value, String monthSold, Integer yearSold, String saleBranch){
        Integer x = 0;
        Boolean branchExists = false;
        ArrayList<Branch> allBranches = ReportingObj.getBranches();
        Sale newSale = new Sale(houseNo, postcode, value, monthSold, yearSold, saleBranch);

        for(Branch br : allBranches){
            if (Objects.equals(newSale.getSaleBranch(), br.getName())){
                branchExists = true;
            }
        }
        if(branchExists == false){
            System.out.println("That branch does not exist");
            main(null);
        }
        for(Branch b : allBranches){
            if(b.getName().equals(saleBranch)){

                for(Sale s:b.getSales()){
                    if(s.getString().equals(newSale.getString())){
                        System.out.println("Sale already exists");
                        main(null);
                    }
                }
                b.addSale(newSale);
                x = 1;
            }

        }

    }
}
