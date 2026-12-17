import java.util.Scanner;
public class Main {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        double percentage = sc.nextDouble();
        int backlogs = sc.nextInt();
        int graduationYear = sc.nextInt();

        Candidate candidate = new Candidate(name,percentage,backlogs,graduationYear);

        Job job = new Job("Infosys","Java developer", 65.0,0,2026);

        

        
        

        

        System.out.println("==========================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("==========================");
        System.out.println();

        System.out.println("Candidate : " + candidate.getName());
        System.out.println("Company : " + job.getCompany());
        System.out.println("Role : " + job.getRole());
        System.out.println();

        EligibilityChecker e = new EligibilityChecker();
        boolean eligible = e.evaluate(candidate,job);
       System.out.println("Eligibility: " + (eligible ? "ELIGIBLE" :  "NOT ELIGIBLE"));
        System.out.println("==========================");

    }
}