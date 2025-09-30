package Unit2exp5;
import java.util.ArrayList;
import java.util.Scanner;
public class PartA{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<String> list=new ArrayList<>();
        for(int i=0;i<3;i++){
            list.add(sc.nextLine());
        }
        int sum=0;
        for(String ele:list){
            sum+=Integer.parseInt(ele);
        }
        System.out.println(sum);
        sc.close();
    }
}
