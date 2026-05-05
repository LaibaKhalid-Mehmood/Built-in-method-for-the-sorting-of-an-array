
import java.util.Arrays;
public class Array{
        static void main(String[] args) {

            //Example-1
            //Sorting an array  using built in method sort
            Number num[]=new Number[]{10,40,5,100,50};
            Arrays.sort(num);

            for(Number nums:num){
                System.out.print(nums+ " ");
            }

            System.out.println();

            //Example-2
            String string[]=new String[]{"Usman","Ali","Ahmed","Hamza"};
            Arrays.sort(string);

            for(String strings:string){
                System.out.print(strings+" ");
            }
        }



    }

