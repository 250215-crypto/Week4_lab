import java.util.Scanner;
public class Main_problem2 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        Sensor[] sensors=new Sensor[5];
        double sum=0;
        for (int i = 0; i < sensors.length; i++) {
            System.out.println("enter location near sensor "+(i+1)+":");
            String location=scanner.nextLine();
            System.out.println("enter temp reading: ");
            double reading=scanner.nextDouble();
            scanner.nextLine();
            sensors[i]=new Sensor(location,reading);
            sum+=sensors[i].getReading(); //are you reading this?)
        }
        double average=sum/ sensors.length;
        System.out.println("\nAverage temp: "+average);
        scanner.close();
    }
}
