import java.util.Scanner;
public class ReportingIO {
    String branchName;
    Reporting ReportingObj = new Reporting();
    public static void main(String[] args) {

        Scanner newScanner = new Scanner(System.in);

        System.out.println("Menu:");
        System.out.println("1) enter Branch data");
        System.out.println("2) enter Sale data:");
        System.out.println("3) Reporting options");

        String userInput = newScanner.nextLine();

        if(userInput.equals("1")){
            System.out.println("enter name of branch:");
            String branchName = newScanner.nextLine();
            createBranch(branchName, ReportingObj   );
        } else if(userInput.equals("2")) {
            //enter sale data
        } else if(userInput.equals("3")) {
            //view reporting options
        } else {
            System.out.println("input not valid");
            main(null);
        }

    }

    public static void createBranch(String newBranchName, Reporting ReportingObj){
        //create branch
        System.out.println("creating branch");
        new Branch(newBranchName);
        ReportingObj.add
    }
}
