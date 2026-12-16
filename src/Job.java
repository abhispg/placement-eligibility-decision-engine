public class Job {
    private String Company;
    private String Role;
    private double  minimumPercentage;
    private int maximumBacklogs;
    private int requiredGraduationYear;
    
    public Job(String company, String role, double minimumPercentage, int maximumBacklogs, int requiredGraduationYear) {
        this.Company = company;
        this.Role = role;
        this.minimumPercentage = minimumPercentage;
        this.maximumBacklogs = maximumBacklogs;
        this.requiredGraduationYear = requiredGraduationYear;
    }

    public String getCompany() {
        return Company;
    }

    public String getRole() {
        return Role;
    }

    public double getMinimumPercentage() {
        return minimumPercentage;
    }

    public int getMaximumBacklogs() {
        return maximumBacklogs;
    }

    public int getRequiredGraduationYear() {
        return requiredGraduationYear;
    }

    

}
