import java.util.Scanner;

public class MaxDigitOccur{
    public static int[] InputArry(Scanner sc){
        System.out.println("Enter the size:- ");
        int n=sc.nextInt();
        int[] input=new int[n];
        System.out.println("Enter the Array Element:- ");
        for(int i=0;i<n;i++){
            input[i]=sc.nextInt();
        }
        return input;
    }
    public static int mostFreq(int input1,int input2,int input3,int input4){
        int[] freq=new int[10];
        countDigit(input1,freq);
        countDigit(input2,freq);
        countDigit(input3,freq);
        countDigit(input4,freq);
        int maxfreq=0,result=0;
        for(int i=0;i<10;i++){
            if((freq[i]>maxfreq)||((freq[i]==maxfreq)&&(i>result))){
                maxfreq=freq[i]++;
                result=i;
            }
        }
        return result;
    }
    public static void countDigit(int num,int[] freq){
        if(num==0){
            freq[0]++;
            return;
        }
        num=Math.abs(num);
        while(num!=0){
            int Digit=num%10;
            freq[Digit]++;
            num=num/10;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] input = InputArry(sc);
        if(input.length<4){
            System.out.println("Enter the 4 no.:- ");
            return;
        }
        int digit=mostFreq(input[0],input[1],input[2],input[3]);
        System.out.println("result is:- "+digit);
    }
}