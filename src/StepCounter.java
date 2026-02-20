public class StepCounter {
    private static  int totalStepsAllUsers=0;
    private int IndividualSteps=0;
    public void walk(int steps){
        if (steps>0){
            IndividualSteps+=steps;
            totalStepsAllUsers+=steps;
        }
    }

    public int getIndividualSteps() {
        return IndividualSteps;
    }
    public static int getTotalStepsAllUsers(){
        return totalStepsAllUsers;
    }
    public static void ResetGlobalSteps(){
        totalStepsAllUsers=0;
    }
}
