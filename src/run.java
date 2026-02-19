import java.util.Random;
public class run {
    public static void main(String []args) {
        int[] numbers = new int[100000];
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100000);
        }
        StopWatch stopwatch = new StopWatch();
        stopwatch.start();
        selectionSort(numbers);
        stopwatch.stop();
        System.out.println("Elapsed time:" + stopwatch.getElapsedTime() + " milleseconds");
    }
    public static void selectionSort(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            int minIndex=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[minIndex]){
                    minIndex=j;
                }
        }
            int temp=arr[i];
            arr[i]=arr[minIndex];
            arr[minIndex]=temp;
    }
} }
