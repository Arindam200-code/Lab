import java.util.Scanner;

public class simpleEncoded{
    public static int[] InputArry(Scanner sc){
        System.out.println("Enter the size is:- ");
        //Take a value of n
        int n=sc.nextInt();
        //Create a array
        int[] encoded = new int[n];
        //Insert arrry element
        System.out.println("Enter Element:- ");
        for(int i=0;i<n;i++){
            encoded[i]=sc.nextInt();
        }
        return encoded;
    }
    public static int[] firstSum(int[] encoded){
        int[] original=new int[encoded.length];
        original[encoded.length-1]=encoded[encoded.length-1];
        for(int i=encoded.length-2;i>=0;i--){
            original[i]=encoded[i]-original[i+1];
        }
        int firstElement=original[0];

        int sum=0;
        for(int i=0;i<encoded.length;i++){
            sum+=original[i];
        }
        int[] result=new  int[2];
        result[0]=firstElement;
        result[1]=sum;
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] encoded= InputArry(sc);
        int[] Sum=firstSum(encoded);
        System.out.println("First Element is:- "+ Sum[0]);
        System.out.println("Sum is:- "+Sum[1]);
    }
}