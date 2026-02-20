public class Main_problem4 {
    public static void main(String[] args){
        StopWatch_prob4 watch=new StopWatch_prob4();
        watch.start();
        for (int i = 0; i < 1_000_000; i++) {
            MathTool.factorialRecursive(20);
        }
        watch.stop();
        long recursiveTime= watch.getElapsedTime();
        watch.start();
        for (int i = 0; i < 1_000_000; i++) {
            MathTool.factorialIterative(20);
        }
        watch.stop();
        long iterativeTime=watch.getElapsedTime();
        System.out.println("recursive time: "+recursiveTime+" ms");
        System.out.println("iterative time: "+iterativeTime+" ms");
    }
}
