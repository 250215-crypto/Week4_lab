public class Main_problem3 {
    public static void main(String[] args){
        StepCounter userA=new StepCounter();
        StepCounter userB=new StepCounter();
        userA.walk(3000);
        userB.walk(5000);
        System.out.println("user a steps: "+userA.getIndividualSteps());
        System.out.println("user b steps: "+userB.getIndividualSteps());
        System.out.println("total steps: "+StepCounter.getTotalStepsAllUsers());
        userA.walk(2000);
        System.out.println("\nafter user a walks more: ");
        System.out.println("user a walks more: "+userA.getIndividualSteps());
        System.out.println("user b walks: "+userB.getIndividualSteps());
        System.out.println("total steps: "+StepCounter.getTotalStepsAllUsers());
        StepCounter.ResetGlobalSteps();
        System.out.println("after resetting global steps--- ");
        System.out.println("total steps: "+StepCounter.getTotalStepsAllUsers());
    }
}
