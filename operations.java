import java.util.*;
public class operations {
    public static void main(String args[]){
        Scanner h=new Scanner(System.in);
        int a=h.nextInt();
        int b=h.nextInt();
        int sum=a+b;
        System.out.println("The sum is:"+sum);
        int sub=a-b;
        System.out.println("The subtration is:"+sub);
        int mul=a*b;
        System.out.println("the multiplication is:"+mul);
        float div=(float)a/b;
         int mod=a%b;
        if(b!=0){
            System.out.println("the division is:"+div);
             System.out.println("the modulus is:"+mod);

        }else{
            System.out.println("Division by zero is not possible.");
        }

    }
}
