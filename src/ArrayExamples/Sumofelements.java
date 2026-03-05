package ArrayExamples;

public class Sumofelements {
    static void main() {
        int[]arr={1,3,4,5};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            System.out.println("Sum is:" +sum);
        }
    }
}
