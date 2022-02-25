import java.util.Scanner;
import java.util.ArrayList;
import java.util.Objects;

/**
 * This is the ReportingIO class which handles user input and instantiates the reporting object.
 * <br>
 * Because it instantiates the reporting object, it also creates an empty list of branches with this.
 * <br>
 * Furthermore, this class handles adding new Branches and Sales, and validating input.
 * <br>
 * This class is static, so it is not instantiated, and has a main method from which the program is run.
 */

public class ReportingIO {
    private static Reporting ReportingObj = new Reporting();
    private static ArrayList<String> branchNameList = new ArrayList<String>();
    private static Integer mainCount = 0;


    /**
     * The main method is the method the program is ran from.
     * <br>
     * It provides the user with options for them to input; such as adding branch, adding sale, and viewing reporting stats.
     * <br>
     * After running these methods based on user choice, main calls itself unless the user decides to quit the program.
     * @param args
     */
    public static void main(String[] args) {
        try{
            mainCount += 1;
            Scanner newScanner = new Scanner(System.in);
            System.out.println("Menu:");
            System.out.println("1) Create branch");
            System.out.println("2) Create sale");
            System.out.println("3) Reporting options");
            System.out.println("4) End program");
            if(mainCount == 1){
                System.out.println("5) Test case");}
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
                for (Branch b: ReportingObj.getBranches()){
                    if (b.getSales().size() == 0){
                        System.out.println("please make sure branch is not empty before accessing reporting options");
                        main(null);
                    }
                }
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

            }else if (nextLine.equals("5")){

                if(mainCount == 1){
                    System.out.println("beginning test case");
                    testCase();
                } else {
                System.out.println("Test case must be ran 1st");
                main(null);
                }
            } else {
                System.out.println("please input a number between 1 and 5");
                main(null);
            }


        } catch(Exception e) {
            System.out.println("incorrect input");
            main(null);
        }
    }


    /**
     * This method instantiates a branch and adds it to branches (list in reporting), once it has checked the branch doesn't already exist
     * @param newBranchName The input name of the new Branch being created
     * @param ReportingObj The Instantiated reporting object in which branches are stored as a list
     *
     */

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

    /**
     * This is the test case that can be selected on 1st run of main.
     * <br>
     * it tests adding sales, adding branches, and each reporting method.
     */
    public static void testCase(){

        System.out.println("Creating 1st branch with following data:");
        createBranch("testBranch1", ReportingObj);
        ArrayList<Branch> branchList = new ArrayList<Branch>();
        branchList = ReportingObj.getBranches();
        System.out.println("name: " + branchList.get(0).getName() + "\n");

        System.out.println("Creating 2nd branch with following data:");
        createBranch("testBranch2", ReportingObj);
        branchList = ReportingObj.getBranches();
        System.out.println("name: " + branchList.get(1).getName() + "\n");

        System.out.println("Creating 1st sale with following data:");
        createSale(10,"NE24HE", 100000F,"July",2010, "testBranch1");
        branchList = ReportingObj.getBranches();
        System.out.println(branchList.get(0).getSales().get(0).getString() + "\n");

        System.out.println("Creating 2nd sale with following data:");
        createSale(11,"CA157HP", 500000F,"October",2010, "testBranch2");
        branchList = ReportingObj.getBranches();
        System.out.println(branchList.get(1).getSales().get(0).getString() + "\n");

        System.out.println("Creating 3rd sale with following data:");
        createSale(12,"CA104DE", 200000F,"March",2010, "testBranch1");
        branchList = ReportingObj.getBranches();
        System.out.println(branchList.get(1).getSales().get(0).getString() + "\n");

        System.out.println("Testing 1st reporting option: returning branch with highest average sale in year '2010' ");
        System.out.println(ReportingObj.getBranchWithLargestAvgSaleValueForYear(2010) + "\n");

        System.out.println("Testing 2nd reporting option: getting largest sale ever for any branch: ");
        System.out.println(ReportingObj.getLargestSale() + "\n");

        System.out.println("Testing 3rd reporting option: getting a list of sales with value greater than '500000': ");
        System.out.println(ReportingObj.getLargestSale() + "\n");

        System.exit(0);
    }


    /**
     * Takes in user input arguments to instantiate a sale object, once checking that sale doesn't exist already, and that the associated branch exists.
     * <br>
     * Then, adds that sale to the list of sales in the given branch.
     */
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
