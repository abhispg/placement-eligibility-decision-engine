public class GraduationyearRule extends EligibilityRule{

    @Override
    public String getRuleName() {
        return "Graduationyear";
    }

    @Override
    public boolean check(Candidate candidate, Job job) {
        return candidate.getGraduationYear()==job.getRequiredGraduationYear();
    }
    
}
